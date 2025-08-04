package defpackage;

import android.widget.FrameLayout;
import android.widget.LinearLayout;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.webapp.rootscreen.WebAppRootScreen;

/* loaded from: classes2.dex */
public final class glf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppRootScreen Y;
    public final /* synthetic */ lpc Z;
    public final /* synthetic */ FrameLayout w0;
    public final /* synthetic */ LinearLayout x0;
    public final /* synthetic */ a9a y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glf(WebAppRootScreen webAppRootScreen, lpc lpcVar, FrameLayout frameLayout, LinearLayout linearLayout, a9a a9aVar, Continuation continuation) {
        super(2, continuation);
        this.Y = webAppRootScreen;
        this.Z = lpcVar;
        this.w0 = frameLayout;
        this.x0 = linearLayout;
        this.y0 = a9aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        glf glfVar = (glf) n((pmf) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        glfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        glf glfVar = new glf(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
        glfVar.X = obj;
        return glfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        pmf pmfVar = (pmf) this.X;
        k77[] k77VarArr = WebAppRootScreen.K0;
        WebAppRootScreen webAppRootScreen = this.Y;
        webAppRootScreen.x0().setTitle(pmfVar.a);
        WebAppRootScreen.C0(webAppRootScreen.x0(), pmfVar.b);
        mmf mmfVar = mmf.a;
        lmf lmfVar = pmfVar.c;
        boolean zF = hhd.f(lmfVar, mmfVar);
        lpc lpcVar = this.Z;
        FrameLayout frameLayout = this.w0;
        if (zF) {
            lpcVar.setVisibility(8);
            int childCount = frameLayout.getChildCount();
            LinearLayout linearLayout = this.x0;
            if (childCount <= 1 || frameLayout.getChildAt(1) != linearLayout) {
                if (frameLayout.getChildCount() > 1) {
                    frameLayout.removeViewAt(1);
                }
                frameLayout.addView(linearLayout, 1);
            }
            webAppRootScreen.D0(false);
        } else if (hhd.f(lmfVar, nmf.a)) {
            lpcVar.setVisibility(8);
            int childCount2 = frameLayout.getChildCount();
            a9a a9aVar = this.y0;
            if (childCount2 <= 1 || frameLayout.getChildAt(1) != a9aVar) {
                if (frameLayout.getChildCount() > 1) {
                    frameLayout.removeViewAt(1);
                }
                frameLayout.addView(a9aVar, 1);
            }
            webAppRootScreen.D0(false);
        } else {
            if (!(lmfVar instanceof omf)) {
                throw new NoWhenBranchMatchedException();
            }
            lpcVar.setVisibility(0);
            if (frameLayout.getChildCount() > 1) {
                frameLayout.removeViewAt(1);
            }
            webAppRootScreen.D0(((omf) lmfVar).a);
        }
        return jue.a;
    }
}
