package tgb.cryptoexchange.merchantcontrol.projection;

import tgb.cryptoexchange.commons.enums.ProviderAccount;

public interface MerchantDealIdProjection {

    ProviderAccount getMerchant();

    String getAppId();

    Long getDealId();

}
