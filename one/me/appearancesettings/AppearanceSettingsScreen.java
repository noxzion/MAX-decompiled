package one.me.appearancesettings;

import android.annotation.SuppressLint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a06;
import defpackage.a24;
import defpackage.bc;
import defpackage.bf3;
import defpackage.c32;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.d8;
import defpackage.dh4;
import defpackage.dr;
import defpackage.e07;
import defpackage.eba;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.fea;
import defpackage.hq;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.ip;
import defpackage.iq;
import defpackage.jj7;
import defpackage.js;
import defpackage.jy9;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.ky9;
import defpackage.l;
import defpackage.m;
import defpackage.m7c;
import defpackage.mq;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.nge;
import defpackage.nq;
import defpackage.nte;
import defpackage.o4a;
import defpackage.pae;
import defpackage.pq;
import defpackage.qpc;
import defpackage.qq;
import defpackage.r7e;
import defpackage.re3;
import defpackage.rnc;
import defpackage.rq;
import defpackage.s;
import defpackage.s16;
import defpackage.s59;
import defpackage.sq;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.ub;
import defpackage.uq;
import defpackage.urd;
import defpackage.vda;
import defpackage.vq;
import defpackage.wn6;
import defpackage.wq;
import defpackage.x4a;
import defpackage.xs7;
import defpackage.yq4;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/appearancesettings/AppearanceSettingsScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "appearance-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class AppearanceSettingsScreen extends Widget {
    public static final /* synthetic */ k77[] Z = {new khb(AppearanceSettingsScreen.class, "chatPreview", "getChatPreview()Lone/me/appearancesettings/view/ChatAppearanceSelectorView;", 0), wn6.e(m7c.a, AppearanceSettingsScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0)};
    public final cpf X;
    public final t97 Y;
    public final jj7 a;
    public final t97 b;
    public final n0c c;
    public final t97 o;

    public AppearanceSettingsScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(new m(9), (s16) null, 6);
        this.b = createViewModelLazy(dr.class, new s(5, new m(10)));
        this.c = viewBinding(jy9.d);
        viewBinding(jy9.h);
        hq hqVar = hq.a;
        r7e r7eVarD = hqVar.getAccessor().d(x4a.class);
        this.o = r7eVarD;
        this.X = new cpf(new mq(l0()), ((x4a) r7eVarD.getValue()).a(), 2);
        this.Y = hqVar.getAccessor().d(ip.class);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getW0() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    public final dr l0() {
        return (dr) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c32 c32Var = new c32(getContext(), ((x4a) this.o.getValue()).a());
        c32Var.setId(jy9.d);
        c32Var.setBackgroundSelectedListener(new qq(l0()));
        xs7.E(getViewLifecycleScope(), null, null, new rq(c32Var, this, null), 3);
        nea neaVar = new nea(getContext(), 6);
        neaVar.setId(jy9.j);
        neaVar.setForm(fea.a);
        neaVar.setTitle(ky9.j);
        neaVar.setLeftActions(new vda(new l(9, this)));
        TextView textView = new TextView(getContext());
        textView.setId(jy9.i);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        nge ngeVar = nte.t;
        ngeVar.b(textView, yq4.b);
        s59 s59Var = km4.y0;
        textView.setTextColor(s59Var.r(textView).getText().f);
        textView.setText(d8.u(textView.getContext(), ky9.h));
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        recyclerView.setId(jy9.h);
        recyclerView.setLayoutParams(new re3(-1, 0));
        recyclerView.setAdapter(this.X);
        recyclerView.setItemAnimator(null);
        recyclerView.j(new iq(0));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        TextView textView2 = new TextView(getContext());
        textView2.setId(jy9.f);
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        ngeVar.b(textView2, yq4.b);
        textView2.setTextColor(s59Var.r(textView2).getText().f);
        textView2.setText(d8.u(textView2.getContext(), ky9.d));
        float[] fArr = new float[8];
        int i = 0;
        for (int i2 = 8; i < i2; i2 = 8) {
            fArr[i] = dh4.c().getDisplayMetrics().density * 16.0f;
            i++;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        js.D(shapeDrawable, s59Var.n(getContext()).g().b().f);
        eba ebaVar = new eba(getContext());
        ebaVar.setId(jy9.g);
        ebaVar.setLayoutParams(new re3(0, 0));
        ebaVar.setValueFrom(0.0f);
        ebaVar.setValueTo(5.0f);
        ebaVar.setStepSize(1.0f);
        ebaVar.setValue(((qpc) ((ip) this.Y.getValue())).d("app.extra.text.size.mode", 1));
        ebaVar.setBackground(shapeDrawable);
        TextView textView3 = new TextView(getContext());
        textView3.setId(jy9.e);
        textView3.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        nte.C.b(textView3, yq4.b);
        textView3.setTextColor(s59Var.r(textView3).getText().f);
        textView3.setText(d8.u(textView3.getContext(), ky9.c));
        a24.Z(textView3, 300L, new ub(ebaVar, 1, textView3));
        ebaVar.F0.add(new nq(textView3, this));
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        float f = 12;
        float f2 = 16;
        constraintLayout.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        constraintLayout.setLayoutParams(layoutParams);
        hq hqVar = hq.a;
        ez3.N(new ck5(ez3.J(new bc((t0c) ((o4a) hqVar.getAccessor().c(o4a.class)).a, 1, this), ((n3a) ((pae) hqVar.getAccessor().d(pae.class).getValue())).a()), new sq(c32Var, null), 5), getViewLifecycleScope());
        constraintLayout.addView(c32Var);
        constraintLayout.addView(textView);
        constraintLayout.addView(recyclerView);
        constraintLayout.addView(textView2);
        constraintLayout.addView(textView3);
        constraintLayout.addView(ebaVar);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = c32Var.getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = textView.getId();
        bf3VarP.d(id2, 3, c32Var.getId(), 4);
        float f3 = 24;
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id2, 4));
        bf3VarP.d(id2, 6, 0, 6);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        int id3 = recyclerView.getId();
        bf3VarP.d(id3, 3, textView.getId(), 4);
        float f4 = 6;
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, 0, 7);
        int id4 = textView2.getId();
        bf3VarP.d(id4, 3, recyclerView.getId(), 4);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 6, 0, 6);
        new hw9(bf3VarP, 6, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        int id5 = textView3.getId();
        bf3VarP.d(id5, 3, recyclerView.getId(), 4);
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id5, 4));
        bf3VarP.d(id5, 7, 0, 7);
        new hw9(bf3VarP, 7, id5, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        int id6 = ebaVar.getId();
        bf3VarP.d(id6, 3, textView2.getId(), 4);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id6, 4));
        bf3VarP.d(id6, 6, 0, 6);
        bf3VarP.d(id6, 7, 0, 7);
        bf3VarP.a(constraintLayout);
        LinearLayout linearLayout = new LinearLayout(getContext());
        ek8.h(linearLayout);
        linearLayout.setOrientation(1);
        linearLayout.addView(neaVar);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ScrollView scrollView = new ScrollView(linearLayout.getContext());
        scrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        scrollView.addView(constraintLayout);
        linearLayout.addView(scrollView);
        urd.B(new pq(this, textView, textView2, textView3, shapeDrawable, c32Var, null), linearLayout);
        return linearLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        e07.B(new ck5(l0().J0, new uq(this, null), 5), getViewLifecycleScope());
        e07.B(new ck5(l0().M0, new vq(this, null), 5), getViewLifecycleScope());
        e07.B(new ck5(l0().K0, new wq(2, null), 5), getViewLifecycleScope());
        l0().z();
    }
}
