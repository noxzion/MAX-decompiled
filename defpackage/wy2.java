package defpackage;

import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class wy2 implements j39 {
    public static final Logger a = Logger.getLogger(wy2.class.getName());

    @Override // defpackage.j39
    public final InputStream b(String str) {
        InputStream resourceAsStream = wy2.class.getResourceAsStream(str);
        if (resourceAsStream == null) {
            a.log(Level.WARNING, "File " + str + " not found");
        }
        return resourceAsStream;
    }
}
