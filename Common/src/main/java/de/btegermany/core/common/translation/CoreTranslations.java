package de.btegermany.core.common.translation;

import de.btegermany.core.common.player.CommonPlayerWrapper;
import lombok.RequiredArgsConstructor;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static de.btegermany.core.common.translation.Language.DE;
import static de.btegermany.core.common.translation.Language.EN;

// unused currently
@RequiredArgsConstructor
public class CoreTranslations {
    private final Map<String, LangEntry> langValues = new HashMap<>();

    public void loadTranslations() {
        CompletableFuture.runAsync(() -> {
            try (HttpClient client = HttpClient.newHttpClient()) {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://cms.bte-germany.de/items/core_lang"))
                        .GET()
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() != 200) {
                    throw new RuntimeException("Loading core translations failed with status code " + response.statusCode() + ": " + response.body());
                }

                JSONArray data = new JSONArray(response.body());
                for (int i = 0; i < data.length(); i++) {
                    JSONObject object = data.getJSONObject(i);
                    LangEntry entry = new LangEntry(
                            object.getString(DE),
                            object.getString(EN)
                    );
                    this.langValues.put(object.getString("key"), entry);
                }
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public <A> String getRaw(A audience, String messageKey) {
        if (audience instanceof CommonPlayerWrapper<?>) {
            return this.getRawPlayer((CommonPlayerWrapper<?>) audience, messageKey);
        }
        return this.langValues.get(messageKey).valueEN;
    }

    public <P extends CommonPlayerWrapper<?>> String getRawPlayer(P player, String messageKey) {
        LangEntry entry = this.langValues.get(messageKey);
        if (player.getLanguage().equals(DE)) {
            return entry.valueDE;
        }
        return entry.valueEN;
    }

    private record LangEntry(String valueDE, String valueEN) {}
}
