package tgb.cryptoexchange.merchantcontrol.projection;

import tgb.cryptoexchange.commons.enums.ProviderAccount;
import tgb.cryptoexchange.merchantcontrol.enums.FiatCurrency;

import java.time.Instant;

public interface MerchantDealTotalProjection {

    ProviderAccount getMerchant();

    FiatCurrency getFiatCurrency();

    Long getTotalAmount();

    Instant getDealLastDate();

}
