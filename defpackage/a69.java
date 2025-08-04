package defpackage;

import android.text.style.TypefaceSpan;

/* loaded from: classes2.dex */
public final class a69 extends TypefaceSpan implements uu7 {
    public final int a;

    public a69() {
        super("monospace");
        this.a = 5;
    }

    @Override // defpackage.qt3
    public final qt3 copy() {
        return new a69();
    }

    @Override // defpackage.uu7
    public final int getType() {
        return this.a;
    }
}
