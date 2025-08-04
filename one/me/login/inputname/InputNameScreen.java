package one.me.login.inputname;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a06;
import defpackage.a24;
import defpackage.adc;
import defpackage.bf3;
import defpackage.c70;
import defpackage.ck5;
import defpackage.cs;
import defpackage.d8;
import defpackage.dh4;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.f03;
import defpackage.fea;
import defpackage.fs5;
import defpackage.ged;
import defpackage.hc9;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hp7;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.ik5;
import defpackage.j9a;
import defpackage.jc3;
import defpackage.jge;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jpb;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.ko7;
import defpackage.lc3;
import defpackage.lu7;
import defpackage.lx6;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mda;
import defpackage.mhe;
import defpackage.mx6;
import defpackage.n0c;
import defpackage.nea;
import defpackage.nf;
import defpackage.nte;
import defpackage.nx6;
import defpackage.ob7;
import defpackage.or3;
import defpackage.px6;
import defpackage.q02;
import defpackage.qna;
import defpackage.qx6;
import defpackage.re3;
import defpackage.rf0;
import defpackage.rnc;
import defpackage.rr3;
import defpackage.s16;
import defpackage.sgc;
import defpackage.sx6;
import defpackage.sy6;
import defpackage.sz6;
import defpackage.t13;
import defpackage.t97;
import defpackage.taf;
import defpackage.to2;
import defpackage.urd;
import defpackage.utb;
import defpackage.vda;
import defpackage.vgc;
import defpackage.wia;
import defpackage.wx3;
import defpackage.xp8;
import defpackage.y2b;
import defpackage.y9;
import defpackage.ygc;
import defpackage.yq4;
import defpackage.zcc;
import defpackage.zma;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lone/me/login/inputname/InputNameScreen;", "Lone/me/sdk/arch/Widget;", "", "Lzma;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.KEY_TOKEN, "phone", "Ly2b;", "presetAvatars", "(Ljava/lang/String;Ljava/lang/String;Ly2b;)V", "login_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class InputNameScreen extends Widget implements zma, lc3 {
    public static final /* synthetic */ k77[] F0 = {new khb(InputNameScreen.class, ApiProtocol.KEY_TOKEN, "getToken()Ljava/lang/String;", 0), m4b.g(m7c.a, InputNameScreen.class, "phone", "getPhone()Ljava/lang/String;", 0), new khb(InputNameScreen.class, "nameInput", "getNameInput()Lone/me/sdk/uikit/common/views/OneMeTextInput;", 0), new khb(InputNameScreen.class, "surnameInput", "getSurnameInput()Lone/me/sdk/uikit/common/views/OneMeTextInput;", 0), new khb(InputNameScreen.class, "buttonsContainer", "getButtonsContainer()Lone/me/login/inputname/AnimatedOneMeButton;", 0), new hc9(InputNameScreen.class, "nameText", "getNameText()Ljava/lang/String;"), new hc9(InputNameScreen.class, "surnameText", "getSurnameText()Ljava/lang/String;")};
    public final n0c A0;
    public final n0c B0;
    public final n0c C0;
    public final jr D0;
    public final jr E0;
    public final sy6 X;
    public final t97 Y;
    public final t97 Z;
    public final /* synthetic */ lu7 a;
    public final jr b;
    public final jr c;
    public final jj7 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public InputNameScreen(String str, String str2, y2b y2bVar) {
        this(jjd.j(new wia("screen:input_name:token", str), new wia("screen:input_name:phone", str2), new wia("screen:input_name:avatars", y2bVar)));
    }

    @Override // defpackage.zma
    public final void X(boolean z) {
        ((hp7) this.y0.getValue()).b.m(null, Boolean.FALSE);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getX() {
        return this.X;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.o;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        Object objPrevious;
        rr3 rr3Var;
        if (i == jpb.oneme_login_input_name_confirmation_return) {
            sz6 sz6Var = (sz6) this.w0.getValue();
            sz6Var.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString("screen:input_phone:phone", "");
            sgc sgcVar = sz6Var.a;
            ArrayList arrayListE = sgcVar.e();
            HashSet hashSet = new HashSet();
            Iterator it = new adc(sgcVar.e()).iterator();
            while (true) {
                ListIterator listIterator = ((zcc) it).b;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                vgc vgcVar = (vgc) listIterator.previous();
                if (hhd.f(vgcVar.b, "InputPhoneScreen")) {
                    break;
                } else {
                    hashSet.add(vgcVar);
                }
            }
            ListIterator listIterator2 = arrayListE.listIterator(arrayListE.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator2.previous();
                    if (hhd.f(((vgc) objPrevious).b, "InputPhoneScreen")) {
                        break;
                    }
                }
            }
            vgc vgcVar2 = (vgc) objPrevious;
            if (vgcVar2 == null || (rr3Var = vgcVar2.a) == null) {
                return;
            }
            rr3Var.getArgs().clear();
            rr3Var.getArgs().putAll(bundle2);
            arrayListE.removeAll(hashSet);
            sgcVar.P(arrayListE, null);
        }
    }

    public final nf l0() {
        return (nf) this.C0.T0(this, F0[4]);
    }

    public final mda m0() {
        return (mda) this.A0.T0(this, F0[2]);
    }

    public final mda n0() {
        return (mda) this.B0.T0(this, F0[3]);
    }

    public final String o0() {
        k77 k77Var = F0[6];
        return (String) this.E0.a(this);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setLayoutParams(new re3(-1, -1));
        nea neaVar = new nea(constraintLayout.getContext(), 6);
        neaVar.setId(jpb.oneme_login_input_name_toolbar);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new mx6(this, 0)));
        constraintLayout.addView(neaVar);
        TextView textView = new TextView(constraintLayout.getContext());
        textView.setId(jpb.oneme_login_input_name_title);
        textView.setLayoutParams(new re3(-1, -2));
        textView.setGravity(17);
        nte.c.b(textView, yq4.b);
        urd.B(new y9(3, null, 12), textView);
        textView.setText(d8.u(getContext(), utb.oneme_login_input_name_title));
        constraintLayout.addView(textView);
        TextView textView2 = new TextView(constraintLayout.getContext());
        textView2.setId(jpb.oneme_login_input_name_description);
        textView2.setLayoutParams(new re3(-1, -2));
        textView2.setGravity(17);
        nte.l.b(textView2, yq4.b);
        urd.B(new y9(3, null, 13), textView2);
        textView2.setText(d8.u(getContext(), utb.oneme_login_input_name_description));
        constraintLayout.addView(textView2);
        mda mdaVar = new mda(constraintLayout.getContext());
        mdaVar.setId(jpb.oneme_login_input_name);
        mdaVar.setLayoutParams(new re3(-1, -2));
        float f = 76;
        mdaVar.setMinimumHeight(a24.X(dh4.c().getDisplayMetrics().density * f));
        mdaVar.setHint(d8.u(getContext(), utb.oneme_login_input_name_hint_name));
        k77 k77Var = F0[5];
        mdaVar.setText((String) this.D0.a(this));
        mdaVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(60)});
        int i = j9a.a;
        mdaVar.setBackgroundColorAttr(Integer.valueOf(i));
        urd.B(new to2(3, null, 1), mdaVar);
        constraintLayout.addView(mdaVar);
        mda mdaVar2 = new mda(constraintLayout.getContext());
        mdaVar2.setId(jpb.oneme_login_input_surname);
        mdaVar2.setLayoutParams(new re3(-1, -2));
        mdaVar2.setBackgroundColorAttr(Integer.valueOf(i));
        mdaVar2.setMinimumHeight(a24.X(f * dh4.c().getDisplayMetrics().density));
        mdaVar2.setHint(d8.u(getContext(), utb.oneme_login_input_name_hint_surname));
        mdaVar2.setText(o0());
        mdaVar2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(60)});
        urd.B(new to2(3, null, 2), mdaVar2);
        constraintLayout.addView(mdaVar2);
        nf nfVar = new nf(constraintLayout.getContext());
        nfVar.setClipToOutline(true);
        nfVar.setId(jpb.oneme_login_input_name_btn_container);
        nfVar.setLayoutParams(new re3(-1, -2));
        nfVar.setupDisabledButton(new t13(26));
        nfVar.setupActiveButton(new t13(27));
        constraintLayout.addView(nfVar);
        bf3 bf3VarP = a06.p(constraintLayout);
        int i2 = jpb.oneme_login_input_name_toolbar;
        bf3VarP.d(i2, 6, 0, 6);
        bf3VarP.d(i2, 3, 0, 3);
        bf3VarP.d(i2, 7, 0, 7);
        int i3 = jpb.oneme_login_input_name_title;
        bf3VarP.d(i3, 6, 0, 6);
        float f2 = 12;
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, i3, 4));
        bf3VarP.d(i3, 3, jpb.oneme_login_input_name_toolbar, 4);
        float f3 = 24;
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, i3, 4));
        bf3VarP.d(i3, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, i3, 4));
        int i4 = jpb.oneme_login_input_name_description;
        bf3VarP.d(i4, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, i4, 4));
        bf3VarP.d(i4, 3, jpb.oneme_login_input_name_title, 4);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, i4, 4));
        bf3VarP.d(i4, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, i4, 4));
        int i5 = jpb.oneme_login_input_name;
        bf3VarP.d(i5, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, i5, 4));
        bf3VarP.d(i5, 3, jpb.oneme_login_input_name_description, 4);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, i5, 4));
        bf3VarP.d(i5, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, i5, 4));
        int i6 = jpb.oneme_login_input_surname;
        bf3VarP.d(i6, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, i6, 4));
        bf3VarP.d(i6, 3, jpb.oneme_login_input_name, 4);
        hr1.q(8, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, i6, 4));
        bf3VarP.d(i6, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, i6, 4));
        int i7 = jpb.oneme_login_input_name_btn_container;
        bf3VarP.d(i7, 6, 0, 6);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, i7, 4));
        bf3VarP.d(i7, 4, 0, 4);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 4, i7, 4));
        bf3VarP.d(i7, 7, 0, 7);
        new hw9(bf3VarP, 7, i7, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(constraintLayout);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        n0().a.setOnFocusChangeListener(null);
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 156 || getView() == null) {
            return;
        }
        sx6 sx6VarP0 = p0();
        taf.o(sx6VarP0.w0, ged.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        mhe mheVar = view instanceof mhe ? (mhe) view : null;
        if (mheVar != null) {
            mheVar.onThemeChanged(km4.y0.r(view));
        }
        l0().setActiveButtonClickListener(new lx6(this, 2));
        nf nfVarL0 = l0();
        k77 k77Var = F0[5];
        nfVarL0.setEnabled(((String) this.D0.a(this)).length() > 0);
        m0().b(new mx6(this, 1));
        n0().b(new mx6(this, 2));
        p0().q(o0(), n0().a.isFocused());
        n0().a.setOnFocusChangeListener(new xp8(1, new mx6(this, 3)));
        ex9 ex9VarH = getRouter().h();
        if (ex9VarH != null) {
            ex9VarH.a(this.lifecycleOwner, new or3(6, this));
        }
        q02 q02Var = p0().x0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(q02Var, getViewLifecycleOwner().R(), ob7Var), new qx6(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(new ik5(wx3.e(p0().Y, getViewLifecycleOwner().R(), ob7Var), 8), new px6(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((hp7) this.y0.getValue()).c, getViewLifecycleOwner().R(), ob7Var), new nx6(null, this), 5), getViewLifecycleScope());
    }

    public final sx6 p0() {
        return (sx6) this.z0.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0() {
        k77[] k77VarArr = BottomSheetWidget.B0;
        jc3 jc3VarC = rf0.c(utb.oneme_login_input_name_confirmation_title, 6, null);
        int i = utb.oneme_login_input_name_confirmation_description;
        k77 k77Var = F0[1];
        jc3VarC.f(new jge(i, cs.g0(new Object[]{(String) this.c.a(this)})));
        jc3VarC.d(jpb.oneme_login_input_name_confirmation_cancel, new hge(utb.oneme_login_input_name_confirmation_cancel));
        jc3VarC.b(jpb.oneme_login_input_name_confirmation_return, new hge(utb.oneme_login_input_name_confirmation_return));
        ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
        confirmationBottomSheetE.setTargetController(this);
        rr3 parentController = this;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        confirmationBottomSheetE.y0(this);
        if (sgcVarS != null) {
            vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
            rf0.k(false, vgcVar, true, "BottomSheetWidget");
            sgcVarS.G(vgcVar);
        }
    }

    public InputNameScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new lu7();
        this.b = new jr(String.class, "screen:input_name:token");
        this.c = new jr(String.class, "screen:input_name:phone");
        this.o = new jj7(new fs5(16), (s16) null, 6);
        this.X = sy6.d;
        ko7 ko7Var = ko7.a;
        this.Y = ko7Var.getAccessor().d(qna.class);
        this.Z = ko7Var.getAccessor().d(f03.class);
        this.w0 = ez3.O(3, new lx6(this, 0));
        this.x0 = ko7Var.getAccessor().d(c70.class);
        this.y0 = m40getSharedViewModelcp94BC8("LoginScope", hp7.class, null);
        this.z0 = createViewModelLazy(sx6.class, new js5(3, new lx6(this, 1)));
        this.A0 = viewBinding(jpb.oneme_login_input_name);
        this.B0 = viewBinding(jpb.oneme_login_input_surname);
        this.C0 = viewBinding(jpb.oneme_login_input_name_btn_container);
        this.D0 = new jr(String.class, "", "screen:input_name:name");
        this.E0 = new jr(String.class, "", "screen:input_name:surname");
    }
}
