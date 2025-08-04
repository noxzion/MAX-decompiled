package one.me.login;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.az1;
import defpackage.hp7;
import defpackage.ib7;
import defpackage.jpb;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.sgc;
import defpackage.vgc;
import kotlin.Metadata;
import one.me.login.inputphone.InputPhoneScreen;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/login/LoginScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "login_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class LoginScreen extends Widget {
    public static final /* synthetic */ k77[] c;
    public final n0c a;
    public final String b;

    static {
        khb khbVar = new khb(LoginScreen.class, "loginRouter", "getLoginRouter()Lcom/bluelinelabs/conductor/Router;", 0);
        m7c.a.getClass();
        c = new k77[]{khbVar};
    }

    public LoginScreen() {
        super(null, 0, 3, null);
        this.a = Widget.childRouter$default(this, jpb.oneme_login_conductor, null, 2, null);
        this.b = "LoginScope";
        createViewModelLazy(hp7.class, new js5(11, new ib7(8)));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getO0() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        az1 az1Var = new az1(getContext());
        az1Var.setId(jpb.oneme_login_conductor);
        az1Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return az1Var;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        k77[] k77VarArr = c;
        k77 k77Var = k77VarArr[0];
        n0c n0cVar = this.a;
        if (((sgc) n0cVar.T0(this, k77Var)).n()) {
            return;
        }
        ((sgc) n0cVar.T0(this, k77VarArr[0])).e = 1;
        ((sgc) n0cVar.T0(this, k77VarArr[0])).R(new vgc(new InputPhoneScreen(), null, null, null, false, -1));
    }
}
