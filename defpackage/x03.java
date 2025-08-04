package defpackage;

import android.util.CloseGuard;

/* loaded from: classes.dex */
public final class x03 implements y03 {
    public final CloseGuard a = new CloseGuard();

    @Override // defpackage.y03
    public final void a() {
        this.a.warnIfOpen();
    }

    @Override // defpackage.y03
    public final void c(String str) {
        this.a.open(str);
    }

    @Override // defpackage.y03
    public final void close() {
        this.a.close();
    }
}
