package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ik1 extends ConstraintLayout implements ms3, bi1, zh1, bwa {
    public final gm1 K0;
    public final t97 L0;
    public final t97 M0;
    public b N0;
    public final t97 O0;
    public final t97 P0;
    public final t97 Q0;
    public final t97 R0;
    public PointF S0;
    public final ViewStub T0;
    public final ViewStub U0;
    public f5f V0;
    public ns3 W0;
    public final t97 X0;
    public bk1 Y0;
    public ws7 Z0;
    public bga a1;
    public boolean b1;
    public gk1 c1;
    public ewa d1;

    public ik1(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L0 = bh1.a.c();
        this.M0 = ez3.O(3, new dk1(this, 4));
        final int i = 0;
        this.O0 = ez3.O(3, new s16() { // from class: fk1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return ik1.x(context, this);
                    default:
                        cf1 cf1Var = new cf1(context);
                        cf1Var.setPipTheme(qda.a);
                        cf1Var.setPipMode(ze1.b);
                        cf1Var.setId(View.generateViewId());
                        ik1 ik1Var = this;
                        cf1Var.setListener(new wwc(5, ik1Var));
                        cf1Var.setVisibility(8);
                        cf1Var.setVideoLayoutUpdatesControllerProvider(new dk1(ik1Var, 3));
                        return cf1Var;
                }
            }
        });
        final int i2 = 1;
        this.P0 = ez3.O(3, new s16() { // from class: fk1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return ik1.x(context, this);
                    default:
                        cf1 cf1Var = new cf1(context);
                        cf1Var.setPipTheme(qda.a);
                        cf1Var.setPipMode(ze1.b);
                        cf1Var.setId(View.generateViewId());
                        ik1 ik1Var = this;
                        cf1Var.setListener(new wwc(5, ik1Var));
                        cf1Var.setVisibility(8);
                        cf1Var.setVideoLayoutUpdatesControllerProvider(new dk1(ik1Var, 3));
                        return cf1Var;
                }
            }
        });
        this.Q0 = ez3.O(3, new b5(context, 11));
        this.R0 = ez3.O(3, new b5(context, 12));
        this.X0 = ez3.O(3, new di1(8));
        setLayoutParams(new re3(-1, -1));
        gm1 gm1Var = new gm1(context, null);
        gm1Var.setId(uob.call_user_full_avatar);
        gm1Var.setVideoLayoutUpdatesControllerProvider(new dk1(this, 5));
        this.K0 = gm1Var;
        ViewStub viewStub = new ViewStub(context);
        viewStub.setId(uob.call_speaker_opponents_view);
        this.T0 = viewStub;
        ViewStub viewStub2 = new ViewStub(context);
        viewStub2.setId(o1a.C1);
        this.U0 = viewStub2;
        addView(gm1Var, -1, -1);
        addView(viewStub2);
        addView(viewStub);
        addView(getBottomSpaceView());
        addView(getTopSpaceView());
        bf3 bf3VarP = a06.p(this);
        int id = getTopSpaceView().getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = viewStub2.getId();
        bf3VarP.d(id2, 7, 0, 7);
        hr1.q(16, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id2, 4));
        bf3VarP.d(id2, 4, 0, 4);
        int id3 = gm1Var.getId();
        bf3VarP.d(id3, 3, 0, 3);
        bf3VarP.d(id3, 4, 0, 4);
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, 0, 7);
        int id4 = viewStub.getId();
        bf3VarP.d(id4, 4, getBottomSpaceView().getId(), 3);
        hr1.q(4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 4, id4, 4));
        bf3VarP.d(id4, 6, 0, 6);
        bf3VarP.d(id4, 7, 0, 7);
        int id5 = getBottomSpaceView().getId();
        bf3VarP.d(id5, 4, 0, 4);
        bf3VarP.d(id5, 6, 0, 6);
        bf3VarP.d(id5, 7, 0, 7);
        bf3VarP.a(this);
    }

    public static void A(ik1 ik1Var, List list) {
        ik1Var.getOpponentsAdapter().E(list);
    }

    public static void B(ik1 ik1Var) {
        ik1Var.D(ik1Var.getMarginTop());
        ik1Var.u(ik1Var.getMarginBottom());
    }

    private final Space getBottomSpaceView() {
        return (Space) this.R0.getValue();
    }

    private final cf1 getFakePipView() {
        return (cf1) this.P0.getValue();
    }

    private final ls3 getMarginBottom() {
        ls3 ls3Var;
        ls3 ls3Var2 = ls3.d;
        ns3 ns3Var = this.W0;
        return (ns3Var == null || (ls3Var = ((rs3) ns3Var).k) == null) ? ls3Var2 : ls3Var;
    }

    private final ls3 getMarginTop() {
        ls3 ls3Var;
        ls3 ls3Var2 = ls3.d;
        ns3 ns3Var = this.W0;
        return (ns3Var == null || (ls3Var = ((rs3) ns3Var).j) == null) ? ls3Var2 : ls3Var;
    }

    private final ed1 getOpponentsAdapter() {
        return (ed1) this.M0.getValue();
    }

    private final RecyclerView getOpponentsView() {
        return (RecyclerView) this.O0.getValue();
    }

    private final hwa getPipAnimation() {
        return (hwa) this.X0.getValue();
    }

    private final l81 getPipPositionMediator() {
        return (l81) this.L0.getValue();
    }

    private final Space getTopSpaceView() {
        return (Space) this.Q0.getValue();
    }

    private final void setMainSpeaker(ws7 ws7Var) {
        dm1 dm1Var;
        le1 le1Var;
        bk1 bk1Var;
        ws7 ws7Var2 = this.Z0;
        boolean z = !hhd.f(ws7Var2 != null ? ws7Var2.h : null, ws7Var != null ? ws7Var.h : null);
        this.Z0 = ws7Var;
        if (ws7Var == null) {
            dm1Var = dm1.o;
        } else {
            boolean z2 = ws7Var.e;
            dm1Var = !z2 ? dm1.b : (ws7Var.f && z2 && ws7Var.g) ? dm1.c : dm1.a;
        }
        gm1 gm1Var = this.K0;
        gm1Var.setBackgroundState(dm1Var);
        boolean z3 = ws7Var != null && ws7Var.g && ws7Var.e && !ws7Var.f;
        mz9 mz9Var = gm1Var.K0;
        if (mt0.s(mz9Var)) {
            gm1Var.S(z3 ? 128 : 255, false);
        }
        gm1Var.setRaiseHand(ws7Var != null ? ws7Var.j : false);
        mc0 mc0Var = ws7Var != null ? ws7Var.a : null;
        mz9Var.setAvatarUrl(mc0Var != null ? mc0Var.b : null);
        mz9Var.setCustomOverlay(null);
        mz9Var.g(mc0Var != null ? mc0Var.a : null, true);
        gm1Var.O(ws7Var != null ? ws7Var.d : false);
        gm1Var.T(ws7Var != null ? ws7Var.h : null);
        gm1Var.P(ws7Var != null ? ws7Var.m : null, ws7Var != null ? ws7Var.l : null);
        if (ws7Var == null || (le1Var = ws7Var.c) == null) {
            le1Var = le1.c;
        }
        gm1Var.setParticipantId(le1Var);
        if (z && (bk1Var = this.Y0) != null) {
            hze hzeVar = ws7Var != null ? ws7Var.h : null;
            ck1 ck1Var = (ck1) bk1Var;
            if (!hhd.f(ck1Var.b, hzeVar)) {
                ck1Var.b = hzeVar;
                Iterator it = ck1Var.a.iterator();
                while (it.hasNext()) {
                    ((ak1) it.next()).p();
                }
            }
        }
        J(this.b1, null);
    }

    public static void w(ik1 ik1Var, ws7 ws7Var) {
        ik1Var.setMainSpeaker(ws7Var);
    }

    public static RecyclerView x(Context context, ik1 ik1Var) {
        RecyclerView recyclerView = new RecyclerView(context, null);
        recyclerView.setId(uob.call_speaker_opponents_view);
        recyclerView.setAdapter(ik1Var.getOpponentsAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.j(new n51(a24.X(4 * dh4.c().getDisplayMetrics().density), 1));
        recyclerView.setLayoutParams(new re3(-1, -2));
        b bVar = ik1Var.N0;
        if (bVar != null) {
            recyclerView.setRecycledViewPool(bVar);
        }
        return recyclerView;
    }

    public static void y(boolean z, ik1 ik1Var, List list) {
        if (z) {
            ik1Var.getOpponentsAdapter().E(list);
        } else {
            ik1Var.getOpponentsView().post(new c(ik1Var, 17, list));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(defpackage.cf1 r4, android.graphics.PointF r5) {
        /*
            r3 = this;
            android.content.Context r0 = r4.getContext()
            android.graphics.PointF r0 = defpackage.kjd.y(r0)
            ls3 r1 = r3.getMarginBottom()
            int r1 = r1.b()
            if (r1 != 0) goto L18
            if (r5 != 0) goto L15
            r5 = r0
        L15:
            r3.S0 = r5
            return
        L18:
            r1 = 0
            r3.S0 = r1
            android.graphics.PointF r1 = new android.graphics.PointF
            float r2 = r0.x
            float r0 = r0.y
            ls3 r3 = r3.getMarginBottom()
            int r3 = r3.a
            float r3 = (float) r3
            float r0 = r0 - r3
            r1.<init>(r2, r0)
            if (r5 == 0) goto L55
            float r3 = r5.x
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L36
            goto L3c
        L36:
            float r3 = r5.y
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L3e
        L3c:
            r3 = 1
            goto L3f
        L3e:
            r3 = 0
        L3f:
            if (r3 == 0) goto L42
            goto L55
        L42:
            float r3 = r5.y
            float r0 = r1.y
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L56
            android.graphics.PointF r3 = new android.graphics.PointF
            float r5 = r5.x
            float r0 = r1.y
            r3.<init>(r5, r0)
            r5 = r3
            goto L56
        L55:
            r5 = r1
        L56:
            r4.setStartPosition(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik1.C(cf1, android.graphics.PointF):void");
    }

    @Override // defpackage.ms3
    public final void D(ls3 ls3Var) {
        kjd.T(getTopSpaceView(), ls3Var.b());
        this.K0.D(ls3Var);
    }

    public final void F(ewa ewaVar) {
        this.d1 = ewaVar;
        if (ek8.K(this.U0)) {
            getFakePipView().setBoundariesOffset(ewaVar);
        }
    }

    public final void G(ws7 ws7Var, bga bgaVar) {
        int i = 6;
        bga bgaVar2 = this.a1;
        boolean z = (bgaVar2 == null || bgaVar == null || hhd.f(bgaVar2.c, bgaVar.c)) ? false : true;
        if (!ek8.K(this.U0) || !z) {
            setMainSpeaker(ws7Var);
            I(bgaVar);
            return;
        }
        I(bgaVar);
        hwa pipAnimation = getPipAnimation();
        cf1 fakePipView = getFakePipView();
        x2 x2Var = new x2(this, 14, ws7Var);
        pipAnimation.getClass();
        gm1 gm1Var = this.K0;
        k61 k61Var = new k61(x2Var, pipAnimation, gm1Var, i);
        RectF rectF = new RectF(gm1Var.getX(), gm1Var.getY(), gm1Var.getX() + gm1Var.getMeasuredWidth(), gm1Var.getY() + gm1Var.getMeasuredHeight());
        RectF rectF2 = new RectF(fakePipView.getX(), fakePipView.getY(), fakePipView.getX() + fakePipView.getMeasuredWidth(), fakePipView.getY() + fakePipView.getMeasuredHeight());
        float fWidth = rectF2.width() / rectF.width();
        float fHeight = rectF2.height() / rectF.height();
        gm1Var.setPivotX(rectF.top);
        gm1Var.setPivotY(rectF.left);
        if (hwa.b()) {
            gm1Var.setLayerType(2, null);
            fakePipView.setLayerType(2, null);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(gm1Var, (Property<gm1, Float>) View.X, rectF.left, rectF2.left);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(gm1Var, (Property<gm1, Float>) View.Y, rectF.top, rectF2.top);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(gm1Var, (Property<gm1, Float>) View.SCALE_X, 1.0f, fWidth);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(gm1Var, (Property<gm1, Float>) View.SCALE_Y, 1.0f, fHeight);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, dh4.c().getDisplayMetrics().density * 16.0f);
        valueAnimatorOfFloat.addUpdateListener(new zf(gm1Var, 3));
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, valueAnimatorOfFloat, ObjectAnimator.ofFloat(fakePipView, (Property<cf1, Float>) View.ALPHA, 1.0f, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new gwa(pipAnimation, gm1Var, fakePipView, rectF, k61Var));
        animatorSet.start();
    }

    @Override // defpackage.ms3
    public final List H(ks3 ks3Var, ks3 ks3Var2) {
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(ct0.q(getTopSpaceView(), ks3Var, null, 2));
        lg7VarC.add(ct0.q(getBottomSpaceView(), null, ks3Var2, 1));
        if (ek8.K(this.T0)) {
            lg7VarC.add(ct0.n(getOpponentsView(), ks3Var2.a));
        }
        lg7VarC.addAll(this.K0.H(ks3Var, ks3Var2));
        return hwf.a(lg7VarC);
    }

    public final void I(bga bgaVar) {
        boolean z;
        ViewStub viewStub = this.U0;
        if ((bgaVar != null || ek8.K(viewStub)) && !hhd.f(this.a1, bgaVar)) {
            this.a1 = bgaVar;
            cf1 fakePipView = getFakePipView();
            if (ek8.K(viewStub)) {
                z = false;
            } else {
                ViewGroup viewGroup = (ViewGroup) viewStub.getParent();
                int iIndexOfChild = viewGroup.indexOfChild(viewStub);
                viewGroup.removeViewInLayout(viewStub);
                ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
                layoutParams.height = fakePipView.getLayoutParams().height;
                layoutParams.width = fakePipView.getLayoutParams().width;
                fakePipView.setId(viewStub.getId());
                viewGroup.addView(fakePipView, iIndexOfChild, layoutParams);
                cf1 fakePipView2 = getFakePipView();
                m81 m81Var = (m81) getPipPositionMediator();
                m81Var.getClass();
                PointF pointF = m81Var.b;
                C(fakePipView2, new PointF(pointF.x, pointF.y));
                ewa ewaVar = this.d1;
                if (ewaVar != null) {
                    getFakePipView().setBoundariesOffset(ewaVar);
                }
                z = true;
            }
            if (bgaVar != null) {
                getFakePipView().d(bgaVar);
            }
            mt0.k(getFakePipView(), bgaVar != null, z ? 0L : 150L, null, 4);
        }
    }

    public final void J(boolean z, u16 u16Var) {
        ls3 ls3Var;
        if (ek8.K(this.T0)) {
            ns3 ns3Var = this.W0;
            if (ns3Var != null && (ls3Var = ((rs3) ns3Var).k) != null && !ls3Var.c) {
                z = false;
            }
            mt0.k(getOpponentsView(), z, 0L, u16Var, 2);
        }
    }

    @Override // defpackage.bi1
    public final void a(boolean z) {
        if (z) {
            this.K0.a(z);
        }
    }

    @Override // defpackage.zh1
    public final void d(RectF rectF, boolean z) {
        if (mt0.w(this, z)) {
            float f = rectF.left;
            gm1 gm1Var = this.K0;
            gm1Var.setX(f);
            gm1Var.setY(rectF.top);
            gm1Var.setPivotX(0.0f);
            gm1Var.setPivotY(0.0f);
            gm1Var.setScaleX(rectF.width() / gm1Var.getWidth());
            gm1Var.setScaleY(rectF.height() / gm1Var.getHeight());
        }
    }

    @Override // defpackage.zh1
    public final void e(boolean z) {
        if (ek8.K(this.U0)) {
            cf1 fakePipView = getFakePipView();
            if (mt0.w(fakePipView, z) && getShouldScaleMainOpponent()) {
                fakePipView.setAlpha(0.0f);
            }
        }
    }

    @Override // defpackage.zh1
    public final void f(lg7 lg7Var, boolean z, long j) {
        this.K0.f(lg7Var, z, j);
    }

    public boolean getShouldScaleMainOpponent() {
        hze hzeVar;
        hze hzeVar2;
        ws7 ws7Var = this.Z0;
        bga bgaVar = this.a1;
        boolean z = (ws7Var == null || (hzeVar2 = ws7Var.h) == null || !hzeVar2.c) ? false : true;
        boolean z2 = (bgaVar == null || (hzeVar = bgaVar.g) == null || !hzeVar.c) ? false : true;
        if (ws7Var == null || ws7Var.i || !z) {
            if (bgaVar != null && !bgaVar.i && z2) {
                return false;
            }
            if (ws7Var == null || !ws7Var.i || !z) {
                if (bgaVar == null) {
                    return false;
                }
                boolean z3 = bgaVar.i;
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.bi1
    public final void h(lg7 lg7Var, boolean z, long j) {
        this.K0.h(lg7Var, z, j);
    }

    @Override // defpackage.zh1
    public final void o(boolean z) {
        if (z) {
            gm1 gm1Var = this.K0;
            gm1Var.o(z);
            gm1Var.setX(0.0f);
            gm1Var.setY(0.0f);
            gm1Var.setPivotX(0.0f);
            gm1Var.setPivotY(0.0f);
            gm1Var.setScaleX(1.0f);
            gm1Var.setScaleY(1.0f);
            if (ek8.K(this.U0)) {
                getFakePipView().setAlpha(1.0f);
            }
        }
    }

    public final void setCallSpeakerMediator(bk1 bk1Var) {
        this.Y0 = bk1Var;
    }

    public final void setControlsMediator(ns3 ns3Var) {
        this.W0 = ns3Var;
        this.K0.setControlsMediator(ns3Var);
    }

    public final void setListener(gk1 gk1Var) {
        this.c1 = gk1Var;
        this.K0.setListener(gk1Var);
    }

    public final void setOpponents(List<dga> list) {
        dga dgaVar = (dga) o23.X(list);
        List list2 = dgaVar != null ? dgaVar.c : null;
        if (list2 == null) {
            list2 = hw4.a;
        }
        boolean zIsEmpty = list2.isEmpty();
        ViewStub viewStub = this.T0;
        if (!zIsEmpty || ek8.K(viewStub)) {
            ek8.I(viewStub, getOpponentsView(), new dk1(this, 0));
            boolean z = !list2.isEmpty();
            boolean z2 = getOpponentsView().getVisibility() == 0;
            this.b1 = z;
            J(z, new ek1(z2, this, list2));
        }
    }

    public final void setOpponentsViewPool(b bVar) {
        if (ek8.K(this.T0)) {
            getOpponentsView().setRecycledViewPool(bVar);
        }
        this.N0 = bVar;
    }

    public final void setStatus(CharSequence charSequence) {
        this.K0.setStatus(charSequence);
    }

    public final void setTitle(CharSequence charSequence) {
        this.K0.setName(charSequence);
    }

    public final void setVideoLayoutUpdatesController(f5f f5fVar) {
        this.V0 = f5fVar;
    }

    @Override // defpackage.ms3
    public final void u(ls3 ls3Var) {
        kjd.S(getBottomSpaceView(), ls3Var.b());
        if (ek8.K(this.U0) && this.S0 != null) {
            C(getFakePipView(), this.S0);
        }
        this.K0.getClass();
    }
}
