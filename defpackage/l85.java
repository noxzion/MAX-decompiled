package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;
import one.me.webview.FaqWebViewWidget;

/* loaded from: classes2.dex */
public final class l85 extends l5e implements i26 {
    public Uri.Builder X;
    public int Y;
    public final /* synthetic */ FaqWebViewWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l85(FaqWebViewWidget faqWebViewWidget, Continuation continuation) {
        super(2, continuation);
        this.Z = faqWebViewWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l85) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l85(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Uri.Builder builder;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        FaqWebViewWidget faqWebViewWidget = this.Z;
        if (i == 0) {
            wx3.H(obj);
            Uri.Builder builderBuildUpon = Uri.parse(d8.u(faqWebViewWidget.getContext(), cic.I1)).buildUpon();
            this.X = builderBuildUpon;
            this.Y = 1;
            Object objAwaitInternal = faqWebViewWidget.Y.awaitInternal(this);
            if (objAwaitInternal == pu3Var) {
                return pu3Var;
            }
            obj = objAwaitInternal;
            builder = builderBuildUpon;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            builder = this.X;
            wx3.H(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            builder.appendQueryParameter("source", "settings");
        } else {
            builder.appendQueryParameter("source", "reg");
        }
        String string = builder.build().toString();
        k77[] k77VarArr = FaqWebViewWidget.Z;
        faqWebViewWidget.getClass();
        ((sea) faqWebViewWidget.a.T0(faqWebViewWidget, FaqWebViewWidget.Z[0])).loadUrl(string);
        return jue.a;
    }
}
