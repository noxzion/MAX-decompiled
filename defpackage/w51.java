package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;
import java.util.List;
import one.me.calls.ui.view.mode.grid.CallGridLayoutManager;

/* loaded from: classes.dex */
public final class w51 extends ConstraintLayout {
    public final CallGridLayoutManager K0;
    public final RecyclerView L0;
    public final ed1 M0;
    public v51 N0;
    public final t97 O0;
    public dga P0;
    public s16 Q0;
    public final GestureDetector R0;

    /* JADX WARN: Type inference failed for: r9v0, types: [s51] */
    public w51(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.O0 = ez3.O(3, new b5(context, 8));
        this.P0 = dga.o;
        setLayoutParams(new re3(-1, -1));
        this.R0 = new GestureDetector(context, new tz(2, this));
        raf rafVar = raf.c;
        lhd lhdVar = new lhd(5, this);
        final int i = 0;
        s16 s16Var = new s16(this) { // from class: s51
            public final /* synthetic */ w51 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        s16 s16Var2 = this.b.Q0;
                        if (s16Var2 != null) {
                            return (f5f) s16Var2.invoke();
                        }
                        return null;
                    default:
                        return Integer.valueOf(this.b.P0.a);
                }
            }
        };
        final int i2 = 1;
        ed1 ed1Var = new ed1(rafVar, lhdVar, s16Var, null, new s16(this) { // from class: s51
            public final /* synthetic */ w51 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        s16 s16Var2 = this.b.Q0;
                        if (s16Var2 != null) {
                            return (f5f) s16Var2.invoke();
                        }
                        return null;
                    default:
                        return Integer.valueOf(this.b.P0.a);
                }
            }
        }, 18);
        this.M0 = ed1Var;
        float f = 2;
        CallGridLayoutManager callGridLayoutManager = new CallGridLayoutManager(context, a24.X(dh4.c().getDisplayMetrics().density * f), new og0((getScreenInfo().f || getScreenInfo().e) ? 2 : 3, 2, this));
        callGridLayoutManager.K = new t51(this);
        this.K0 = callGridLayoutManager;
        RecyclerView recyclerView = new RecyclerView(context, null);
        recyclerView.setId(uob.call_grid_opponents_view);
        recyclerView.setAdapter(ed1Var);
        recyclerView.setLayoutManager(callGridLayoutManager);
        recyclerView.j(new n51(a24.X(f * dh4.c().getDisplayMetrics().density), 0));
        recyclerView.l(new u51(0, this));
        this.L0 = recyclerView;
        addView(recyclerView, -1, -1);
        bf3 bf3VarP = a06.p(this);
        int id = recyclerView.getId();
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.a(this);
    }

    private final ync getScreenInfo() {
        return (ync) this.O0.getValue();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.R0.onTouchEvent(motionEvent);
    }

    public final void setListener(v51 v51Var) {
        this.N0 = v51Var;
    }

    public final void setOpponents(dga dgaVar) {
        RecyclerView recyclerView = this.L0;
        List list = dgaVar.c;
        int i = dgaVar.a;
        if (i == 0 && list.size() > 2 && getHeight() != -2) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = -2;
            recyclerView.setLayoutParams(layoutParams);
        } else if (i == 0 && list.size() <= 2 && getHeight() != -1) {
            ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.height = -1;
            recyclerView.setLayoutParams(layoutParams2);
        } else if (i > 0 && getHeight() != -1) {
            ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams3.height = -1;
            recyclerView.setLayoutParams(layoutParams3);
        }
        this.P0 = dgaVar;
        this.M0.E(list);
    }

    public final void setOpponentsViewPool(b bVar) {
        this.L0.setRecycledViewPool(bVar);
    }

    public final void setParentSizeProvider(o51 o51Var) {
        this.K0.P = o51Var;
    }

    public final void setVideoLayoutUpdatesControllerProvider(s16 s16Var) {
        this.Q0 = s16Var;
    }
}
