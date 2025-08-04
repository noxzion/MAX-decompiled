package defpackage;

import android.content.UriMatcher;
import android.net.Uri;
import kotlin.coroutines.Continuation;
import ru.ok.messages.NotificationsImagesProvider;

/* loaded from: classes2.dex */
public final class zp9 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ NotificationsImagesProvider Z;
    public final /* synthetic */ Uri w0;
    public final /* synthetic */ ov0 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp9(NotificationsImagesProvider notificationsImagesProvider, Uri uri, ov0 ov0Var, Continuation continuation) {
        super(2, continuation);
        this.Z = notificationsImagesProvider;
        this.w0 = uri;
        this.x0 = ov0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zp9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zp9 zp9Var = new zp9(this.Z, this.w0, this.x0, continuation);
        zp9Var.Y = obj;
        return zp9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        NotificationsImagesProvider notificationsImagesProvider = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            this.Y = ou3Var2;
            this.X = 1;
            UriMatcher uriMatcher = NotificationsImagesProvider.a;
            notificationsImagesProvider.getClass();
            zv1 zv1Var = new zv1(1, urd.y(this));
            zv1Var.n();
            g0 g0VarG = a06.u().g(tr6.a(this.w0));
            zv1Var.d(new sb5(g0VarG, 1));
            g0VarG.m(new bq9(zv1Var, 0), xn1.a);
            Object objM = zv1Var.m();
            if (objM != pu3Var) {
                objM = jue.a;
            }
            if (objM == pu3Var) {
                return pu3Var;
            }
            ou3Var = ou3Var2;
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        this.Y = null;
        this.X = 2;
        obj = NotificationsImagesProvider.a(notificationsImagesProvider, this.x0, ou3Var, this);
        return obj == pu3Var ? pu3Var : obj;
    }
}
