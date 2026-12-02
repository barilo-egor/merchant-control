package tgb.cryptoexchange.merchantcontrol.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.extern.slf4j.Slf4j;
import tgb.cryptoexchange.commons.enums.Merchant;

/**
 * JPA-конвертер {@link Merchant} для безопасного чтения исторических сделок
 * с удалёнными или переименованными константами мерчантов.
 */
@Slf4j
@Converter(autoApply = true)
public class MerchantConverter implements AttributeConverter<Merchant, String> {

    @Override
    public String convertToDatabaseColumn(Merchant attribute) {
        return attribute == null ? null : attribute.name();
    }

    @Override
    public Merchant convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return null;
        }
        try {
            return Merchant.valueOf(dbData);
        } catch (IllegalArgumentException e) {
            log.warn("Неизвестная константа Merchant в БД merchant-control: {}", dbData);
            return null;
        }
    }
}
