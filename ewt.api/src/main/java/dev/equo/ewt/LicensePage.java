package dev.equo.ewt;
import java.util.*;
import java.util.function.*;
import dev.equo.ewt.util.*;
import org.immutables.builder.Builder;
public class LicensePage extends StatefulWidget implements LicensePageI {
  protected LicensePage() {}
  LicensePage(int id) {
    this.id = id;
    if (id <= 0) throw new RuntimeException("Failed to created widget LicensePage");
    this.nativeStruct = factories().takeLastStruct();
  }
  @Builder.Factory
  static LicensePage licensePageLicensePage(Optional<String> applicationName, Optional<String> applicationVersion, Optional<WidgetI> applicationIcon, Optional<String> applicationLegalese) {
    int id = factories().licensePageLicensePage(applicationName,
      applicationVersion,
      applicationIcon.map(WidgetI::build),
      applicationLegalese);
    if (id <= 0) throw new RuntimeException("Failed to created widget LicensePage");
    return new LicensePage(id);
  }
  public static LicensePageLicensePageBuilder licensePage() {
    return LicensePageLicensePageBuilder.licensePageLicensePage();
  }
  public String applicationName() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("licensePageApplicationName not supported on web");
    return factories().LicensePage_readBack_applicationName(nativeStruct);
  }
  public String applicationVersion() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("licensePageApplicationVersion not supported on web");
    return factories().LicensePage_readBack_applicationVersion(nativeStruct);
  }
  public Widget applicationIcon() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("licensePageApplicationIcon not supported on web");
    return factories().LicensePage_readBack_applicationIcon(nativeStruct);
  }
  public String applicationLegalese() {
    if (dev.equo.ewt.web.EwtWebTransport.isWebMode()) throw new UnsupportedOperationException("licensePageApplicationLegalese not supported on web");
    return factories().LicensePage_readBack_applicationLegalese(nativeStruct);
  }
  @Override
  public LicensePage build() {
    return this;
  }
}
