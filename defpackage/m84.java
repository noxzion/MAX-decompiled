package defpackage;

import com.facebook.fresco.middleware.HasExtraData;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes.dex */
public final class m84 implements iq6 {
    public final iq6 a;
    public final iq6 b;
    public final nxa c;
    public final ye d = new ye(1, this);
    public final Map e;

    public m84(ye yeVar, we weVar, nxa nxaVar, Map map) {
        this.a = yeVar;
        this.b = weVar;
        this.c = nxaVar;
        this.e = map;
    }

    @Override // defpackage.iq6
    public final b13 a(ax4 ax4Var, int i, tjb tjbVar, gq6 gq6Var) {
        InputStream inputStreamN;
        iq6 iq6Var;
        gq6Var.getClass();
        ax4Var.n0();
        lq6 lq6VarR = ax4Var.c;
        if ((lq6VarR == null || lq6VarR == lq6.c) && (inputStreamN = ax4Var.n()) != null) {
            t97 t97Var = mq6.d;
            try {
                lq6VarR = xy6.r(inputStreamN);
                ax4Var.c = lq6VarR;
            } catch (IOException e) {
                bm3.z(e);
                throw null;
            }
        }
        Map map = this.e;
        return (map == null || (iq6Var = (iq6) map.get(lq6VarR)) == null) ? this.d.a(ax4Var, i, tjbVar, gq6Var) : iq6Var.a(ax4Var, i, tjbVar, gq6Var);
    }

    public final CloseableStaticBitmap b(ax4 ax4Var, gq6 gq6Var) {
        e13 e13VarA = this.c.a(ax4Var, gq6Var.a);
        try {
            e13VarA.getClass();
            et6 et6Var = et6.d;
            ax4Var.n0();
            int i = ax4Var.o;
            ax4Var.n0();
            CloseableStaticBitmap closeableStaticBitmapOf = CloseableStaticBitmap.of(e13VarA, et6Var, i, ax4Var.X);
            closeableStaticBitmapOf.putExtra(HasExtraData.KEY_IS_ROUNDED, Boolean.FALSE);
            return closeableStaticBitmapOf;
        } finally {
            e13.S(e13VarA);
        }
    }
}
