package defpackage;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* loaded from: classes.dex */
public final class fr extends ild implements b6c {
    public final int a;
    public oh4 b;

    public fr(Context context, int i) {
        this.a = i;
        this.b = new oh4(new File(context.getApplicationInfo().nativeLibraryDir), i);
    }

    @Override // defpackage.b6c
    public final ild a(Context context) {
        this.b = new oh4(new File(context.getApplicationInfo().nativeLibraryDir), this.a | 1);
        return this;
    }

    @Override // defpackage.ild
    public final String b() {
        throw null;
    }

    @Override // defpackage.ild
    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return this.b.c(str, i, threadPolicy);
    }

    @Override // defpackage.ild
    public final void d(int i) {
        this.b.getClass();
    }

    @Override // defpackage.ild
    public final String toString() {
        return "ApplicationSoSource[" + this.b.toString() + "]";
    }
}
