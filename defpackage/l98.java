package defpackage;

import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l98 extends l5e implements i26 {
    public File X;
    public String Y;
    public int Z;
    public final /* synthetic */ n98 w0;
    public final /* synthetic */ yk7 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l98(n98 n98Var, yk7 yk7Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = n98Var;
        this.x0 = yk7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l98) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l98(this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        File fileQ;
        String absolutePath;
        File file;
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        n98 n98Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            fileQ = ((mg5) ((bf5) n98Var.Y.getValue())).q(String.valueOf(System.currentTimeMillis()));
            Uri uriX = at7.x(this.x0.b.toString());
            absolutePath = fileQ.getAbsolutePath();
            if (uriX != null) {
                this.X = fileQ;
                this.Y = absolutePath;
                this.Z = 1;
                if (n98.q(n98Var, fileQ, uriX, this) == pu3Var) {
                    return pu3Var;
                }
                file = fileQ;
                str = absolutePath;
            }
            taf.o(n98Var.z0, new d98(Uri.fromFile(fileQ), absolutePath));
            return jue.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = this.Y;
        file = this.X;
        wx3.H(obj);
        at7.I((xzc) n98Var.Z.getValue(), str, str);
        at7.H((xzc) n98Var.Z.getValue(), str);
        fileQ = file;
        absolutePath = str;
        taf.o(n98Var.z0, new d98(Uri.fromFile(fileQ), absolutePath));
        return jue.a;
    }
}
