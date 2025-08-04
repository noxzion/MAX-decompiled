package defpackage;

import android.opengl.EGLSurface;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class zxf extends b97 implements u16 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ sc1 b;
    public final /* synthetic */ tc1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxf(sc1 sc1Var, tc1 tc1Var) {
        super(1);
        this.b = sc1Var;
        this.c = tc1Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                rc1 rc1Var = (rc1) obj;
                ArrayList arrayList = this.c.i;
                sc1 sc1Var = this.b;
                if (arrayList.remove(sc1Var)) {
                    EGLSurface eGLSurface = sc1Var.a;
                    sc1Var.a = null;
                    rc1Var.e(eGLSurface);
                    sc1Var.a();
                }
                break;
            default:
                this.b.b(this.c, (rc1) obj);
                break;
        }
        return jue.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zxf(tc1 tc1Var, sc1 sc1Var) {
        super(1);
        this.c = tc1Var;
        this.b = sc1Var;
    }
}
