package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import kotlin.coroutines.Continuation;
import one.me.webapp.rootscreen.WebAppRootScreen;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class jlf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ WebAppRootScreen Z;
    public final /* synthetic */ hnf w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlf(String str, WebAppRootScreen webAppRootScreen, hnf hnfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = str;
        this.Z = webAppRootScreen;
        this.w0 = hnfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jlf jlfVar = (jlf) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jlfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jlf jlfVar = new jlf(this.Y, this.Z, this.w0, continuation);
        jlfVar.X = obj;
        return jlfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        WebAppRootScreen webAppRootScreen = this.Z;
        String str = this.Y;
        if (str == null) {
            Context context = webAppRootScreen.getContext();
            vqc vqcVar = (vqc) ((xzc) uif.a.getAccessor().c(xzc.class));
            String string = vqcVar.g.getString("invite-long", null);
            str = string != null ? string : String.format(context.getString(whc.C), Arrays.copyOf(new Object[]{vqcVar.q(PmsKey.f47invitelink, "https://max.ru")}, 1));
        }
        jue jueVar = jue.a;
        hnf hnfVar = this.w0;
        try {
            if (hnfVar == null) {
                String str2 = oyb.g;
                oyb.R(webAppRootScreen.getContext(), str);
            } else {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", (CharSequence) str);
                WebAppRootScreen.w0(webAppRootScreen, intent, hnfVar);
                String str3 = oyb.g;
                Intent intentD = oyb.D(webAppRootScreen.getContext(), intent);
                if (intentD != null) {
                    intent = intentD;
                }
                webAppRootScreen.getContext().startActivity(intent);
            }
            kccVar = jueVar;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (!(kccVar instanceof kcc)) {
            k77[] k77VarArr = WebAppRootScreen.K0;
            webAppRootScreen.z0().evaluateJavascript("window.navigator.__share__receive()", new tea(1));
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            ou3Var.getClass();
            thA.toString();
            k77[] k77VarArr2 = WebAppRootScreen.K0;
            webAppRootScreen.z0().evaluateJavascript("window.navigator.__share__receive(abort)", new tea(1));
        }
        return jueVar;
    }
}
