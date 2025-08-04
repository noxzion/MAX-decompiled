package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final /* synthetic */ class nc0 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ nc0(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                km4.y0.n(this.b).g();
                return -1;
            case 1:
                km4.y0.n(this.b).g();
                return -1728053248;
            default:
                CharSequence charSequenceA = ((mge) obj).a(this.b);
                return charSequenceA == null ? "" : charSequenceA;
        }
    }
}
