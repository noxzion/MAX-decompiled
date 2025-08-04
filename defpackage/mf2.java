package defpackage;

import android.view.View;
import android.widget.TextView;
import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class mf2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mf2 mf2Var = (mf2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mf2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mf2 mf2Var = new mf2(continuation, this.Y);
        mf2Var.X = obj;
        return mf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        yf2 yf2Var = (yf2) this.X;
        k77[] k77VarArr = ChatMediaViewerScreen.O0;
        cw6 cw6VarY0 = this.Y.y0();
        cw6VarY0.y0.setText(yf2Var.a);
        cw6VarY0.z0.setText(yf2Var.b);
        CharSequence charSequence = yf2Var.c;
        int length = charSequence.length();
        t97 t97Var = cw6VarY0.E0;
        t97 t97Var2 = cw6VarY0.D0;
        if (length > 0) {
            ek8.d(cw6VarY0, (View) t97Var2.getValue(), -1);
            ek8.d(cw6VarY0, (View) t97Var.getValue(), -1);
            ((View) t97Var2.getValue()).setVisibility(0);
            ((View) t97Var.getValue()).setVisibility(0);
            ((TextView) t97Var2.getValue()).setText(charSequence);
        } else if (ek8.L(t97Var2)) {
            ((View) t97Var2.getValue()).setVisibility(8);
            ((View) t97Var.getValue()).setVisibility(8);
            ((TextView) t97Var2.getValue()).setText((CharSequence) null);
        }
        t97 t97Var3 = cw6VarY0.A0;
        if (t97Var3.a()) {
            ((mya) t97Var3.getValue()).a(yf2Var.d);
        }
        return jue.a;
    }
}
