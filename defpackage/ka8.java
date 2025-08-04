package defpackage;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ka8 extends fn {
    public ListView A0;
    public boolean B0;
    public long C0;
    public final fx D0;
    public final yb8 Y;
    public final ga8 Z;
    public TextView w0;
    public qb8 x0;
    public ArrayList y0;
    public ja8 z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ka8(Context context) {
        ContextThemeWrapper contextThemeWrapperA = fc8.a(context, false);
        super(contextThemeWrapperA, fc8.b(contextThemeWrapperA));
        this.x0 = qb8.c;
        this.D0 = new fx(8, this);
        this.Y = yb8.d(getContext());
        this.Z = new ga8(this, 1);
    }

    public final void g() {
        if (this.B0) {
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
            Collections.sort(arrayList, zo4.c);
            if (SystemClock.uptimeMillis() - this.C0 < 300) {
                fx fxVar = this.D0;
                fxVar.removeMessages(1);
                fxVar.sendMessageAtTime(fxVar.obtainMessage(1, arrayList), this.C0 + 300);
            } else {
                this.C0 = SystemClock.uptimeMillis();
                this.y0.clear();
                this.y0.addAll(arrayList);
                this.z0.notifyDataSetChanged();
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
        setContentView(trb.mr_chooser_dialog);
        this.y0 = new ArrayList();
        this.z0 = new ja8(getContext(), this.y0);
        ListView listView = (ListView) findViewById(gob.mr_chooser_list);
        this.A0 = listView;
        listView.setAdapter((ListAdapter) this.z0);
        this.A0.setOnItemClickListener(this.z0);
        this.A0.setEmptyView(findViewById(R.id.empty));
        this.w0 = (TextView) findViewById(gob.mr_chooser_title);
        getWindow().setLayout(pfa.p(getContext()), -2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.B0 = false;
        this.Y.f(this.Z);
        this.D0.removeMessages(1);
        super.onDetachedFromWindow();
    }

    @Override // defpackage.fn, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.w0.setText(charSequence);
    }

    @Override // defpackage.fn, android.app.Dialog
    public final void setTitle(int i) {
        this.w0.setText(i);
    }
}
