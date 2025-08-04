package one.me.chats.picker;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.a3;
import defpackage.az1;
import defpackage.b3;
import defpackage.c3;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.f2a;
import defpackage.iw4;
import defpackage.k77;
import defpackage.khb;
import defpackage.lta;
import defpackage.m7c;
import defpackage.mua;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.qr3;
import defpackage.s;
import defpackage.s16;
import defpackage.sgc;
import defpackage.sy6;
import defpackage.t97;
import defpackage.urd;
import defpackage.v11;
import defpackage.vgc;
import defpackage.wn6;
import defpackage.wra;
import defpackage.wx3;
import defpackage.x2;
import defpackage.x2a;
import defpackage.zqd;
import defpackage.zw7;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lone/me/chats/picker/AbstractPickerScreen;", "Lmua;", "T", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public abstract class AbstractPickerScreen<T extends mua> extends Widget {
    public static final /* synthetic */ k77[] w0;
    public final nl0 X;
    public final n0c Y;
    public final n0c Z;
    public final sy6 a;
    public final String b;
    public final t97 c;
    public final nl0 o;

    static {
        khb khbVar = new khb(AbstractPickerScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        n7c n7cVar = m7c.a;
        w0 = new k77[]{khbVar, wn6.e(n7cVar, AbstractPickerScreen.class, "chips", "getChips()Lone/me/sdk/uikit/common/views/OneMeContactsChipGroup;", 0), wn6.f(AbstractPickerScreen.class, "mainContainer", "getMainContainer()Landroid/view/ViewGroup;", 0, n7cVar), wn6.f(AbstractPickerScreen.class, "pickerWidgetContainer", "getPickerWidgetContainer()Landroid/view/ViewGroup;", 0, n7cVar)};
    }

    public AbstractPickerScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = sy6.d;
        this.b = "PickerScreen";
        this.c = createViewModelLazy(wra.class, new s(1, new x2(this, 0, bundle)));
        final int i = 0;
        this.o = binding(new s16(this) { // from class: y2
            public final /* synthetic */ AbstractPickerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                mge mgeVar;
                AbstractPickerScreen abstractPickerScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = AbstractPickerScreen.w0;
                        return abstractPickerScreen.o0(abstractPickerScreen.getContext());
                    default:
                        k77[] k77VarArr2 = AbstractPickerScreen.w0;
                        CharSequence charSequenceA = null;
                        x2a x2aVar = new x2a(abstractPickerScreen.getContext(), null);
                        EditText editText = x2aVar.getEditText();
                        zqd zqdVarR0 = abstractPickerScreen.r0();
                        if (zqdVarR0 != null && (mgeVar = (mge) ((grd) zqdVarR0).getValue()) != null) {
                            charSequenceA = mgeVar.a(x2aVar.getContext());
                        }
                        editText.setHint(charSequenceA);
                        x2aVar.setCallback(new otf(abstractPickerScreen, x2aVar));
                        x2aVar.getEditText().addTextChangedListener(new z2(0, abstractPickerScreen));
                        return x2aVar;
                }
            }
        });
        final int i2 = 1;
        this.X = binding(new s16(this) { // from class: y2
            public final /* synthetic */ AbstractPickerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                mge mgeVar;
                AbstractPickerScreen abstractPickerScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = AbstractPickerScreen.w0;
                        return abstractPickerScreen.o0(abstractPickerScreen.getContext());
                    default:
                        k77[] k77VarArr2 = AbstractPickerScreen.w0;
                        CharSequence charSequenceA = null;
                        x2a x2aVar = new x2a(abstractPickerScreen.getContext(), null);
                        EditText editText = x2aVar.getEditText();
                        zqd zqdVarR0 = abstractPickerScreen.r0();
                        if (zqdVarR0 != null && (mgeVar = (mge) ((grd) zqdVarR0).getValue()) != null) {
                            charSequenceA = mgeVar.a(x2aVar.getContext());
                        }
                        editText.setHint(charSequenceA);
                        x2aVar.setCallback(new otf(abstractPickerScreen, x2aVar));
                        x2aVar.getEditText().addTextChangedListener(new z2(0, abstractPickerScreen));
                        return x2aVar;
                }
            }
        });
        this.Y = viewBinding(f2a.f0);
        this.Z = viewBinding(f2a.d0);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public sy6 getB() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public abstract Iterable l0();

    public abstract lta m0();

    public abstract Widget n0(String str);

    public abstract nea o0(Context context);

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setId(f2a.f0);
        linearLayout.addView(t0(), new FrameLayout.LayoutParams(-1, -2));
        if (q0() != null) {
            zw7 zw7Var = new zw7(linearLayout.getContext());
            zw7Var.setMaxHeight(a24.X(100 * dh4.c().getDisplayMetrics().density));
            zw7Var.addView(q0(), new LinearLayout.LayoutParams(-1, -2));
            linearLayout.addView(zw7Var, new LinearLayout.LayoutParams(-1, -2));
            View view = new View(linearLayout.getContext());
            urd.B(new a3(3, null, 0), view);
            linearLayout.addView(view, new LinearLayout.LayoutParams(-1, a24.W(dh4.c().getDisplayMetrics().density * 0.5d)));
        }
        az1 az1Var = new az1(linearLayout.getContext());
        az1Var.setId(f2a.d0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 112;
        linearLayout.addView(az1Var, layoutParams);
        sgc childRouter = getChildRouter(az1Var);
        Widget widgetN0 = n0(this.b);
        widgetN0.setRetainViewMode(qr3.b);
        if (!childRouter.n()) {
            childRouter.R(new vgc(widgetN0, null, null, null, false, -1));
        }
        Iterator it = l0().iterator();
        while (it.hasNext()) {
            linearLayout.addView((View) it.next());
        }
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.addView(linearLayout);
        return frameLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new v11(iw4.a, u0().X, new c3(this, null, 0)), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(u0().w0, getViewLifecycleOwner().R(), ob7.o), new b3(null, this), 5), getViewLifecycleScope());
    }

    public abstract mua p0();

    public x2a q0() {
        k77 k77Var = w0[1];
        return (x2a) this.X.getValue();
    }

    public abstract zqd r0();

    public final ViewGroup s0() {
        return (ViewGroup) this.Y.T0(this, w0[2]);
    }

    public final nea t0() {
        k77 k77Var = w0[0];
        return (nea) this.o.getValue();
    }

    public final wra u0() {
        return (wra) this.c.getValue();
    }

    public abstract Set v0(Bundle bundle);
}
