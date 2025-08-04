package defpackage;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class r8 implements u16 {
    public static final r8 a = new r8();

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        return String.valueOf(((WeakReference) obj).get());
    }
}
