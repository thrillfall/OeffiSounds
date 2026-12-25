package de.danoeh.antennapod.parser.feed;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

import de.danoeh.antennapod.model.feed.Feed;
import de.danoeh.antennapod.model.feed.FeedItem;

@RunWith(RobolectricTestRunner.class)
public class AudiothekJsonFeedParserTest {

    @Test
    public void parseFeed_programSetJson_createsFeedAndItems() throws Exception {
        String json = "{"
                + "\"data\":{"
                + "\"programSet\":{"
                + "\"id\":\"8758656\","
                + "\"coreId\":\"urn:ard:show:44b142e0544f2807\","
                + "\"title\":\"Das Portal - ARD Science-Fiction-Hörspiele\","
                + "\"synopsis\":\"Synopsis\","
                + "\"sharingUrl\":\"https://www.ardaudiothek.de/sendung/foo/urn:ard:show:bar/\","
                + "\"image\":{\"url1X1\":\"https://img.example/{width}.jpg\"},"
                + "\"items\":{"
                + "\"nodes\":[{"
                + "\"publicationId\":\"urn:ard:publication:abc\","
                + "\"title\":\"Episode 1\","
                + "\"synopsis\":\"Episode synopsis\","
                + "\"publicationStartDateAndTime\":\"2026-01-22T00:01:39+01:00\","
                + "\"duration\":10,"
                + "\"sharingUrl\":\"https://www.ardaudiothek.de/episode/urn:ard:episode:abc/\","
                + "\"audios\":[{\"url\":\"https://example.com/audio.mp3\"}]"
                + "}]"
                + "}"
                + "}"
                + "}"
                + "}";

        File tmp = File.createTempFile("audiothek", ".json");
        try (OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(tmp), StandardCharsets.UTF_8)) {
            w.write(json);
        }

        Feed feed = new Feed("https://api.ardaudiothek.de/programsets/8758656", null);
        feed.setLocalFileUrl(tmp.getAbsolutePath());

        FeedHandler handler = new FeedHandler();
        FeedHandlerResult result = handler.parseFeed(feed);

        assertNotNull(result);
        assertEquals("Das Portal - ARD Science-Fiction-Hörspiele", result.feed.getTitle());
        assertEquals("https://www.ardaudiothek.de/sendung/foo/urn:ard:show:bar/", result.feed.getLink());
        assertNotNull(result.feed.getImageUrl());

        assertNotNull(result.feed.getItems());
        assertTrue(result.feed.getItems().size() >= 1);

        FeedItem item = result.feed.getItems().get(0);
        assertEquals("Episode 1", item.getTitle());
        assertNotNull(item.getMedia());
        assertEquals("https://example.com/audio.mp3", item.getMedia().getDownloadUrl());

        // cleanup
        //noinspection ResultOfMethodCallIgnored
        tmp.delete();
    }

    @Test
    public void parseFeed_nullDownloadUrl_fallsBackToUrl() throws Exception {
        String json = "{"
                + "\"data\":{"
                + "\"programSet\":{"
                + "\"title\":\"Test\","
                + "\"items\":{"
                + "\"nodes\":[{"
                + "\"title\":\"Episode with null downloadUrl\","
                + "\"synopsis\":\"Synopsis\","
                + "\"audios\":[{\"url\":\"https://example.com/audio.mp3\",\"downloadUrl\":null}]"
                + "}]"
                + "}"
                + "}"
                + "}"
                + "}";

        File tmp = File.createTempFile("audiothek", ".json");
        try (OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(tmp), StandardCharsets.UTF_8)) {
            w.write(json);
        }

        Feed feed = new Feed("https://api.ardaudiothek.de/programsets/1", null);
        feed.setLocalFileUrl(tmp.getAbsolutePath());

        FeedHandler handler = new FeedHandler();
        FeedHandlerResult result = handler.parseFeed(feed);

        FeedItem item = result.feed.getItems().get(0);
        assertNotNull(item.getMedia());
        assertEquals("https://example.com/audio.mp3", item.getMedia().getDownloadUrl());

        //noinspection ResultOfMethodCallIgnored
        tmp.delete();
    }

    @Test
    public void parseFeed_bothUrlsNull_itemIsSkipped() throws Exception {
        String json = "{"
                + "\"data\":{"
                + "\"programSet\":{"
                + "\"title\":\"Test\","
                + "\"items\":{"
                + "\"nodes\":[{"
                + "\"title\":\"Episode with no audio\","
                + "\"synopsis\":\"Synopsis\","
                + "\"audios\":[{\"url\":null,\"downloadUrl\":null}]"
                + "}]"
                + "}"
                + "}"
                + "}"
                + "}";

        File tmp = File.createTempFile("audiothek", ".json");
        try (OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(tmp), StandardCharsets.UTF_8)) {
            w.write(json);
        }

        Feed feed = new Feed("https://api.ardaudiothek.de/programsets/1", null);
        feed.setLocalFileUrl(tmp.getAbsolutePath());

        FeedHandler handler = new FeedHandler();
        FeedHandlerResult result = handler.parseFeed(feed);

        assertTrue(result.feed.getItems().isEmpty());

        //noinspection ResultOfMethodCallIgnored
        tmp.delete();
    }

    @Test
    public void parseFeed_unpublishedFutureItem_isSkipped() throws Exception {
        String audios = "\"audios\":[{\"url\":\"https://example.com/audio.mp3\"}]";
        String future = "\"publicationStartDateAndTime\":\"2999-12-31T00:03:21+01:00\",";
        String past = "\"publicationStartDateAndTime\":\"2020-12-31T00:03:21+01:00\",";
        String json = "{\"data\":{\"programSet\":{\"title\":\"Test\",\"items\":{\"nodes\":["
                + "{\"id\":\"1\",\"title\":\"Future unpublished\"," + future + "\"isPublished\":false," + audios + "},"
                + "{\"id\":\"2\",\"title\":\"Future published\"," + future + "\"isPublished\":true," + audios + "},"
                + "{\"id\":\"3\",\"title\":\"Past unpublished\"," + past + "\"isPublished\":false," + audios + "}"
                + "]}}}}";

        File tmp = File.createTempFile("audiothek", ".json");
        try (OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(tmp), StandardCharsets.UTF_8)) {
            w.write(json);
        }

        Feed feed = new Feed("https://api.ardaudiothek.de/programsets/1", null);
        feed.setLocalFileUrl(tmp.getAbsolutePath());

        FeedHandlerResult result = new FeedHandler().parseFeed(feed);

        assertEquals(2, result.feed.getItems().size());
        assertEquals("Future published", result.feed.getItems().get(0).getTitle());
        assertEquals("Past unpublished", result.feed.getItems().get(1).getTitle());

        //noinspection ResultOfMethodCallIgnored
        tmp.delete();
    }
}
