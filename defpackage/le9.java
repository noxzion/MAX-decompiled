package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class le9 extends v2 implements je9, xhe, cm3 {
    public static final int H0 = zrb.layout_contact_location;
    public ProgressBar A0;
    public TextView B0;
    public TextView C0;
    public TextView D0;
    public RecyclerView E0;
    public View F0;
    public em3 G0;
    public final di3 X;
    public final g2b Y;
    public final ViewStub Z;
    public final w6a o;
    public final rf4 w0;
    public Group x0;
    public TextView y0;
    public ImageView z0;

    public le9(Context context, w6a w6aVar, di3 di3Var, g2b g2bVar, rf4 rf4Var, ViewStub viewStub) {
        super(context);
        this.o = w6aVar;
        this.X = di3Var;
        this.Y = g2bVar;
        this.w0 = rf4Var;
        this.Z = viewStub;
    }

    @Override // defpackage.xhe
    public final void c() {
        View view = (View) this.c;
        if (view == null) {
            return;
        }
        pda pdaVarR = km4.y0.r(view);
        ((View) this.c).setBackgroundColor(pdaVarR.b().j);
        this.y0.setTextColor(pdaVarR.getText().g);
        this.C0.setTextColor(pdaVarR.getText().f);
        this.B0.setTextColor(pdaVarR.getText().f);
        this.D0.setTextColor(-16745729);
        gp0.D(null, null, js.q(zhc.c0, -16745729, (Context) this.b), null, this.D0);
    }

    @Override // defpackage.v2
    public final void n() {
        this.x0 = (Group) ((View) this.c).findViewById(yqb.layout_contact_location__current_group);
        TextView textView = (TextView) ((View) this.c).findViewById(yqb.layout_contact_location__tv_name);
        this.y0 = textView;
        nte.l.b(textView, yq4.b);
        this.z0 = (ImageView) ((View) this.c).findViewById(yqb.layout_contact_location__iv_live);
        this.A0 = (ProgressBar) ((View) this.c).findViewById(yqb.layout_contact_location__pb_request_location);
        this.B0 = (TextView) ((View) this.c).findViewById(yqb.layout_contact_location__iv_update);
        TextView textView2 = this.y0;
        nge ngeVar = nte.o;
        ngeVar.b(textView2, yq4.b);
        this.C0 = (TextView) ((View) this.c).findViewById(yqb.layout_contact_location__tv_address);
        ngeVar.b(this.y0, yq4.b);
        this.D0 = (TextView) ((View) this.c).findViewById(yqb.layout_contact_location__tv_route);
        nte.B.b(this.y0, yq4.b);
        this.E0 = (RecyclerView) ((View) this.c).findViewById(yqb.layout_contact_location__rv_markers);
        this.F0 = ((View) this.c).findViewById(yqb.layout_contact_location__separator);
        c();
        em3 em3Var = new em3(this.X);
        this.G0 = em3Var;
        em3Var.Z = this;
        em3Var.A(true);
        this.E0.setAdapter(this.G0);
        final int i = 0;
        this.E0.setLayoutManager(new LinearLayoutManager(0, false));
        at7.i(this.D0, new j6(this) { // from class: ke9
            public final /* synthetic */ le9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.o(new ai0(21));
                        break;
                    default:
                        this.b.o(new ai0(22));
                        break;
                }
            }
        });
        final int i2 = 1;
        at7.i((View) this.c, new j6(this) { // from class: ke9
            public final /* synthetic */ le9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.o(new ai0(21));
                        break;
                    default:
                        this.b.o(new ai0(22));
                        break;
                }
            }
        });
    }
}
