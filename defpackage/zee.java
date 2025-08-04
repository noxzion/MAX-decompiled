package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class zee extends hwf {
    public final /* synthetic */ Context d;
    public final /* synthetic */ TextPaint e;
    public final /* synthetic */ hwf f;
    public final /* synthetic */ afe g;

    public zee(afe afeVar, Context context, TextPaint textPaint, hwf hwfVar) {
        this.g = afeVar;
        this.d = context;
        this.e = textPaint;
        this.f = hwfVar;
    }

    @Override // defpackage.hwf
    public final void p(int i) {
        this.f.p(i);
    }

    @Override // defpackage.hwf
    public final void q(Typeface typeface, boolean z) {
        this.g.g(this.d, this.e, typeface);
        this.f.q(typeface, z);
    }
}
