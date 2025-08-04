package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import one.me.rlottie.RLottieFactory;

/* loaded from: classes2.dex */
public final /* synthetic */ class q8 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q8(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return ((RecyclerView) this.c).getRecycledViewPool().getRecycledView(this.b);
            case 1:
                String str = (String) this.c;
                int i = this.b;
                return RLottieFactory.create(new RLottieFactory.Config(new RLottieFactory.Way.Url(str, true, i, i, true), false, true, true, false, 18, null));
            case 2:
                bv4 bv4Var = (bv4) this.c;
                return xs7.E((ou3) bv4Var.f.getValue(), null, null, new av4(this.b, bv4Var, null), 3);
            default:
                ((Integer) obj).getClass();
                uv4 uv4Var = (uv4) this.c;
                int i2 = 0;
                for (Object obj2 : ((rv4) uv4Var.y0.a.getValue()).b) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        p23.G();
                        throw null;
                    }
                    pg7 pg7Var = (pg7) obj2;
                    if (pg7Var instanceof hx1) {
                        int i4 = ((hx1) pg7Var).a;
                        int i5 = this.b;
                        if (i4 == i5) {
                            uv4Var.Y.m(null, new sv4(i5, i2, 0, 4));
                        }
                    }
                    i2 = i3;
                }
                return jue.a;
        }
    }
}
