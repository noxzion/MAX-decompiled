package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.widget.ImageButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ab8 extends fn {
    public RecyclerView A0;
    public boolean B0;
    public xb8 C0;
    public final long D0;
    public long E0;
    public final fx F0;
    public final yb8 Y;
    public final ga8 Z;
    public final Context w0;
    public qb8 x0;
    public ArrayList y0;
    public za8 z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ab8(Context context) {
        ContextThemeWrapper contextThemeWrapperA = fc8.a(context, false);
        super(contextThemeWrapperA, fc8.b(contextThemeWrapperA));
        this.x0 = qb8.c;
        this.F0 = new fx(9, this);
        Context context2 = getContext();
        this.Y = yb8.d(context2);
        this.Z = new ga8(this, 3);
        this.w0 = context2;
        this.D0 = context2.getResources().getInteger(jrb.mr_update_routes_delay_ms);
    }

    public final void g() {
        if (this.C0 == null && this.B0) {
            this.Y.getClass();
            yb8.b();
            ub8 ub8VarC = yb8.c();
            ArrayList arrayList = new ArrayList(ub8VarC == null ? Collections.emptyList() : ub8VarC.g);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                xb8 xb8Var = (xb8) arrayList.get(i);
                if (xb8Var.d() || !xb8Var.g || !xb8Var.h(this.x0)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, zo4.o);
            long jUptimeMillis = SystemClock.uptimeMillis() - this.E0;
            long j = this.D0;
            if (jUptimeMillis < j) {
                fx fxVar = this.F0;
                fxVar.removeMessages(1);
                fxVar.sendMessageAtTime(fxVar.obtainMessage(1, arrayList), this.E0 + j);
            } else {
                this.E0 = SystemClock.uptimeMillis();
                this.y0.clear();
                this.y0.addAll(arrayList);
                this.z0.C();
            }
        }
    }

    public final void h(qb8 qb8Var) {
        if (qb8Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.x0.equals(qb8Var)) {
            return;
        }
        this.x0 = qb8Var;
        if (this.B0) {
            yb8 yb8Var = this.Y;
            ga8 ga8Var = this.Z;
            yb8Var.f(ga8Var);
            yb8Var.a(qb8Var, ga8Var, 1);
        }
        g();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0 = true;
        this.Y.a(this.x0, this.Z, 1);
        g();
    }

    @Override // defpackage.fn, defpackage.g83, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(trb.mr_picker_dialog);
        Context context = this.w0;
        int i = fc8.a;
        getWindow().getDecorView().setBackgroundColor(hq3.a(context, fc8.i(context) ? gmb.mr_dynamic_dialog_background_light : gmb.mr_dynamic_dialog_background_dark));
        this.y0 = new ArrayList();
        ((ImageButton) findViewById(gob.mr_picker_close_button)).setOnClickListener(new jsc(6, this));
        this.z0 = new za8(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(gob.mr_picker_list);
        this.A0 = recyclerView;
        recyclerView.setAdapter(this.z0);
        this.A0.setLayoutManager(new LinearLayoutManager());
        getWindow().setLayout(!context.getResources().getBoolean(zlb.is_tablet) ? -1 : pfa.p(context), context.getResources().getBoolean(zlb.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0 = false;
        this.Y.f(this.Z);
        this.F0.removeMessages(1);
    }
}
