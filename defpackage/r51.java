package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.b;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;

/* loaded from: classes.dex */
public final class r51 extends ConstraintLayout implements ms3 {
    public final t97 K0;
    public final t97 L0;
    public final ViewStub M0;
    public final ViewPager2 N0;
    public final nc6 O0;
    public final z51 P0;
    public final t97 Q0;
    public b R0;
    public q51 S0;
    public f5f T0;
    public ns3 U0;
    public final hg0 V0;

    /* JADX WARN: Type inference failed for: r5v0, types: [p51] */
    /* JADX WARN: Type inference failed for: r6v1, types: [p51] */
    public r51(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        final int i = 0;
        this.K0 = ez3.O(3, new s16(this) { // from class: p51
            public final /* synthetic */ r51 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        r51 r51Var = this.b;
                        return new jc6(r51Var.N0, r51Var.O0);
                    case 1:
                        return this.b.T0;
                    default:
                        return this.b.R0;
                }
            }
        });
        int i2 = 7;
        this.L0 = ez3.O(3, new b5(context, i2));
        this.Q0 = ez3.O(3, new x2(context, i2, this));
        this.V0 = new hg0(1, this);
        setLayoutParams(new re3(-1, -1));
        ViewPager2 viewPager2 = new ViewPager2(context);
        viewPager2.setId(o1a.E1);
        this.N0 = viewPager2;
        ViewStub viewStub = new ViewStub(context);
        viewStub.setId(o1a.D1);
        this.M0 = viewStub;
        final int i3 = 1;
        final int i4 = 2;
        z51 z51Var = new z51(new x3a(5, this), new wwc(4, this), new s16(this) { // from class: p51
            public final /* synthetic */ r51 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        r51 r51Var = this.b;
                        return new jc6(r51Var.N0, r51Var.O0);
                    case 1:
                        return this.b.T0;
                    default:
                        return this.b.R0;
                }
            }
        }, new s16(this) { // from class: p51
            public final /* synthetic */ r51 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        r51 r51Var = this.b;
                        return new jc6(r51Var.N0, r51Var.O0);
                    case 1:
                        return this.b.T0;
                    default:
                        return this.b.R0;
                }
            }
        });
        viewPager2.setAdapter(z51Var);
        this.P0 = z51Var;
        nc6 nc6Var = new nc6(context);
        nc6Var.setId(uob.call_users_speakers_view_tab_layout);
        nc6Var.setBackgroundColor(0);
        nc6Var.setVisibility(8);
        this.O0 = nc6Var;
        addView(viewPager2, getScreenInfo().g ? (getScreenInfo().a * 9) / 16 : 0, getScreenInfo().f ? getScreenInfo().b : 0);
        addView(nc6Var, a24.X(80 * dh4.c().getDisplayMetrics().density), a24.X(24 * dh4.c().getDisplayMetrics().density));
        addView(viewStub, -2, -2);
        bf3 bf3VarP = a06.p(this);
        int id = viewPager2.getId();
        bf3VarP.d(id, 4, nc6Var.getId(), 3);
        hr1.q(6, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 4, id, 4));
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 3, 0, 3);
        int id2 = nc6Var.getId();
        bf3VarP.d(id2, 4, 0, 4);
        hr1.q(8, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 4, id2, 4));
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 7, 0, 7);
        int id3 = viewStub.getId();
        bf3VarP.d(id3, 6, viewPager2.getId(), 6);
        new hw9(bf3VarP, 6, id3, 4).e(a24.X(16 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id3, 4, nc6Var.getId(), 4);
        bf3VarP.d(id3, 3, nc6Var.getId(), 3);
        bf3VarP.d(id3, 7, nc6Var.getId(), 6);
        bf3VarP.g(id3).d.l0 = true;
        bf3VarP.g(id3).d.w = 0.0f;
        bf3VarP.a(this);
    }

    private final jc6 getMediator() {
        return (jc6) this.K0.getValue();
    }

    private final ync getScreenInfo() {
        return (ync) this.L0.getValue();
    }

    private final TextView getScrollToStartView() {
        return (TextView) this.Q0.getValue();
    }

    public static final void w(r51 r51Var, int i) {
        r51Var.getClass();
        boolean z = i > 1;
        ViewStub viewStub = r51Var.M0;
        if (ek8.K(viewStub) || z) {
            ek8.I(viewStub, r51Var.getScrollToStartView(), null);
            mt0.k(r51Var.getScrollToStartView(), z, 0L, null, 6);
        }
    }

    @Override // defpackage.ms3
    public final void D(ls3 ls3Var) {
        kjd.T(this, ls3Var.b());
    }

    @Override // defpackage.ms3
    public final List H(ks3 ks3Var, ks3 ks3Var2) {
        return hw4.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jc6 mediator = getMediator();
        if (!mediator.c) {
            mediator.c = true;
            ViewPager2 viewPager2 = mediator.a;
            f6c adapter = viewPager2.getAdapter();
            mediator.d = adapter;
            if (adapter == null) {
                throw new IllegalStateException("Attached before view pager has an adapter".toString());
            }
            jw4 jw4Var = new jw4(3, mediator);
            mediator.f = jw4Var;
            adapter.z(jw4Var);
            ic6 ic6Var = new ic6(mediator.b);
            mediator.e = ic6Var;
            viewPager2.b(ic6Var);
            mediator.a();
        }
        this.N0.b(this.V0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        f6c f6cVar;
        super.onDetachedFromWindow();
        jc6 mediator = getMediator();
        if (mediator.c) {
            mediator.c = false;
            jw4 jw4Var = mediator.f;
            if (jw4Var != null && (f6cVar = mediator.d) != null) {
                f6cVar.B(jw4Var);
            }
            mediator.f = null;
            mediator.d = null;
            ic6 ic6Var = mediator.e;
            if (ic6Var != null) {
                mediator.a.g(ic6Var);
            }
            mediator.e = null;
        }
        this.N0.g(this.V0);
    }

    public final void setControlsMediator(ns3 ns3Var) {
        this.U0 = ns3Var;
    }

    public final void setListener(q51 q51Var) {
        this.S0 = q51Var;
    }

    public final void setOpponents(List<dga> list) {
        this.P0.E(list);
        int i = list.size() > 1 ? 0 : 8;
        nc6 nc6Var = this.O0;
        nc6Var.setVisibility(i);
        nc6Var.b(list.size(), Math.min(list.size() - 1, this.N0.getCurrentItem()));
        ns3 ns3Var = this.U0;
        if (ns3Var != null) {
            rs3 rs3Var = (rs3) ns3Var;
            D(rs3Var.j);
            u(rs3Var.k);
        }
    }

    public final void setOpponentsViewPool(b bVar) {
        this.R0 = bVar;
    }

    public final void setVideoLayoutUpdatesController(f5f f5fVar) {
        this.T0 = f5fVar;
    }

    @Override // defpackage.ms3
    public final void u(ls3 ls3Var) {
        kjd.S(this, ls3Var.b());
    }
}
