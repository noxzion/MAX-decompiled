package defpackage;

import android.net.Uri;
import android.util.Size;
import androidx.fragment.app.a;
import androidx.fragment.app.b;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fqd extends l5e implements i26 {
    public b X;
    public int Y;
    public final /* synthetic */ a Z;
    public final /* synthetic */ gqd w0;
    public final /* synthetic */ String x0;
    public final /* synthetic */ pae y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqd(a aVar, gqd gqdVar, String str, n3a n3aVar, Continuation continuation) {
        super(2, continuation);
        this.Z = aVar;
        this.w0 = gqdVar;
        this.x0 = str;
        this.y0 = n3aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fqd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fqd(this.Z, this.w0, this.x0, (n3a) this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        b bVar;
        gqd gqdVar = this.w0;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            a aVar = this.Z;
            b bVarT0 = aVar.T0();
            try {
                mg5 mg5Var = gqdVar.a;
                try {
                    mg5Var.getClass();
                    File fileO = mg5Var.o(null, null);
                    String name = fileO.getName();
                    Uri uriX = at7.x(this.x0);
                    try {
                        int i2 = xs7.y;
                        File fileQ = ((o2a) vl.b()).h().q(name);
                        if (!fileQ.exists() && uriX != null) {
                            ete.E(bVarT0.getContentResolver().openInputStream(uriX), fileQ);
                        }
                        try {
                            gqdVar.b.getClass();
                            Size sizeI = tf4.i(bVarT0);
                            int iMin = Math.min(Math.max(sizeI.getWidth(), sizeI.getHeight()), 2048);
                            String absolutePath = fileO.getAbsolutePath();
                            at7.J(absolutePath, absolutePath, iMin, iMin, 100);
                            at7.H(gqdVar.c, absolutePath);
                            Uri uriFromFile = Uri.fromFile(fileO);
                            zr7 zr7VarC = ((n3a) this.y0).c();
                            eqd eqdVar = new eqd(aVar, uriFromFile, absolutePath, null);
                            this.X = bVarT0;
                            this.Y = 1;
                            if (xs7.U(zr7VarC, eqdVar, this) == pu3Var) {
                                return pu3Var;
                            }
                        } catch (Exception e) {
                            e = e;
                            e = e;
                            bVar = bVarT0;
                            udd.s(gqd.d, "startCropImageAsChatBackgroundUseCase: ", e);
                            a06.E(bVar, cic.L2);
                            return jue.a;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = this.X;
            try {
                wx3.H(obj);
            } catch (Exception e5) {
                e = e5;
                udd.s(gqd.d, "startCropImageAsChatBackgroundUseCase: ", e);
                a06.E(bVar, cic.L2);
                return jue.a;
            }
        }
        return jue.a;
    }
}
