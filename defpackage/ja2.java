package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class ja2 extends kr7 {
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja2(int i, int i2, Object obj) {
        super(i);
        this.g = i2;
        this.h = obj;
    }

    @Override // defpackage.kr7
    public final Object a(Object obj) {
        switch (this.g) {
            case 0:
                i22 i22Var = ((ha2) obj).a;
                xm8 xm8Var = i22Var.c;
                if (xm8Var == null) {
                    return null;
                }
                return ((ma2) this.h).d(i22Var, xm8Var, 2, false);
            case 1:
                wia wiaVar = (wia) obj;
                return new tb0(dz9.a, new ub0((CharSequence) wiaVar.a, ((Number) wiaVar.b).longValue()), km4.y0.n((Context) this.h).g());
            default:
                return null;
        }
    }

    @Override // defpackage.kr7
    public void b(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.g) {
            case 2:
                v1f v1fVar = (v1f) obj2;
                w1f w1fVar = (w1f) this.h;
                if (!z) {
                    w1fVar.getClass();
                    break;
                } else {
                    String str = w1fVar.d;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        tn7 tn7Var = tn7.X;
                        long j = v1fVar.b;
                        String str2 = v1fVar.a;
                        int iG = w1fVar.o.g();
                        boolean zA = v1fVar.c.a();
                        StringBuilder sbJ = m4b.j("Player autoplay. State evicted, should free player, \n                                |msgId:", j, ", \n                                |attachId:", str2);
                        sbJ.append("\n                                |states count:");
                        sbJ.append(iG);
                        sbJ.append("\n                                |playing:");
                        sbJ.append(zA);
                        fn6Var.d(tn7Var, str, i0e.E(sbJ.toString()), null);
                    }
                    v1fVar.o.a(v1fVar.c);
                    h9f h9fVar = (h9f) v1fVar.Y.get();
                    if (h9fVar != null) {
                        h9fVar.t();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.kr7
    public int h(Object obj) {
        switch (this.g) {
            case 2:
                return 1;
            default:
                return super.h(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja2(ma2 ma2Var) {
        super(500);
        this.g = 0;
        this.h = ma2Var;
    }
}
