package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class a2g extends ClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) {
        return Objects.equals(str, "com.google.android.gms.iid.MessengerCompat") ? m2g.class : super.loadClass(str, z);
    }
}
