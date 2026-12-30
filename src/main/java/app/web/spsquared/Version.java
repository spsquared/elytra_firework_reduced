// this file only exists to insert the gradle project version into code
package app.web.spsquared;

import com.google.common.collect.ImmutableSet;

public class Version {
    public static final String VERSION = "1.2.1";
    public static final ImmutableSet<String> COMPATIBLE_VERSIONS = ImmutableSet.of("1.1.1", "1.2.0", "1.2.1");
    public static final String NAMESPACE = "elytra_firework_reduced";
}
