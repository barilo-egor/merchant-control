package tgb.cryptoexchange.merchantcontrol.kafka;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Deserializer;
import tgb.cryptoexchange.commons.enums.ProviderAccount;
import tgb.cryptoexchange.merchantcontrol.enums.FiatCurrency;
import tgb.cryptoexchange.merchantcontrol.exception.DeserializeEventException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;

@Data
public class DealReceive {

    private Long dealId;

    private String appId;

    @JsonDeserialize(using = ProviderAccountDeserializer.class)
    private ProviderAccount merchant;

    private FiatCurrency fiatCurrency;

    private Integer amount;

    private Instant createDate;

    @Slf4j
    public static class ProviderAccountDeserializer extends JsonDeserializer<ProviderAccount> {

        @Override
        public ProviderAccount deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            String value = p.getValueAsString();
            if (value == null || value.isBlank()) {
                return null;
            }
            try {
                return ProviderAccount.valueOf(value);
            } catch (IllegalArgumentException e) {
                log.warn("Получен неизвестный мерчант в Kafka-сообщении DealReceive: {}", value);
                return null;
            }
        }
    }

    public static class KafkaDeserializer implements Deserializer<DealReceive> {

        private final ObjectMapper objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule());

        @Override
        public DealReceive deserialize(String topic, byte[] data) {
            try {
                if (data == null) return null;
                return objectMapper.readValue(data, DealReceive.class);
            } catch (Exception e) {
                throw new DeserializeEventException("Error occurred while deserializer value: " + new String(data, StandardCharsets.UTF_8), e);
            }
        }
    }

}
