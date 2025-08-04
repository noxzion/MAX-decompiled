package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class rq3 extends chd {
    public final /* synthetic */ int J0 = 3;
    public final Object K0;
    public final Object L0;
    public Object M0;

    public rq3(Context context, er7 er7Var, ExecutorService executorService, fwd fwdVar) {
        ewd ewdVar = new ewd(context);
        ewdVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        super(ewdVar);
        this.K0 = ewdVar;
        cpf cpfVar = new cpf(executorService, new nfc(28, fwdVar));
        this.L0 = cpfVar;
        ewdVar.setHeaderClickAction(new nya(this, 22, fwdVar));
        RecyclerView recyclerView = ewdVar.b;
        if (er7Var != null) {
            recyclerView.k(new i87(5, er7Var));
        }
        recyclerView.setAdapter(cpfVar);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        switch (this.J0) {
            case 0:
                if (pg7Var instanceof qq3) {
                    ViewGroup viewGroup = (ViewGroup) this.M0;
                    if (viewGroup.getChildCount() <= 0) {
                        Context context = this.a.getContext();
                        Collection collection = ((qq3) pg7Var).a;
                        ((smc) this.K0).getClass();
                        viewGroup.addView(smc.h(context, collection, (u16) this.L0));
                        break;
                    }
                }
                break;
            case 1:
                if (pg7Var instanceof di8) {
                    di8 di8Var = (di8) pg7Var;
                    this.M0 = di8Var;
                    long j = di8Var.a;
                    String str = di8Var.o;
                    kh3 kh3Var = (kh3) this.K0;
                    CharSequence charSequence = di8Var.b;
                    kh3Var.O(j, charSequence, str);
                    kh3Var.setName(charSequence);
                    ryb rybVar = di8Var.w0;
                    ((TextView) this.L0).setText(rybVar != null ? rybVar.a : null);
                    break;
                }
                break;
            case 2:
                if (pg7Var instanceof hud) {
                    hud hudVar = (hud) pg7Var;
                    this.M0 = hudVar;
                    List list = hudVar.X;
                    int size = list.size();
                    ewd ewdVar = (ewd) this.K0;
                    String str2 = String.format(ewdVar.getContext().getResources().getQuantityString(haa.a, size), Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                    CharSequence charSequenceA = hudVar.b.a(ewdVar.getContext());
                    if (charSequenceA == null) {
                        charSequenceA = "";
                    }
                    boolean z = hudVar.w0;
                    int i = z ? iaa.b : iaa.a;
                    u0a u0aVar = z ? u0a.b : u0a.a;
                    gwd gwdVar = ewdVar.a;
                    gwdVar.a.setText(charSequenceA);
                    gwdVar.b.setText(str2);
                    OneMeButton oneMeButton = gwdVar.c;
                    oneMeButton.setText(i);
                    oneMeButton.setMode(u0aVar);
                    oneMeButton.setVisibility(0);
                    ((cpf) this.L0).E(list);
                    break;
                }
                break;
            default:
                g25 g25Var = (g25) pg7Var;
                ((TextView) this.K0).setText(g25Var.a);
                StringBuilder sb = new StringBuilder();
                sb.append("completedTasks: ");
                sb.append(g25Var.c);
                sb.append(", activeTasks: ");
                int i2 = g25Var.o;
                sb.append(i2);
                sb.append(", idleThreads: ");
                sb.append(g25Var.b);
                sb.append(", tasksInQueue: ");
                sb.append(i2);
                ((TextView) this.L0).setText(sb);
                ((TextView) this.M0).setText("isShutdown: " + g25Var.Y + ", isTerminated: " + g25Var.Z);
                break;
        }
    }

    @Override // defpackage.chd
    public void B(pg7 pg7Var, Object obj) {
        switch (this.J0) {
            case 1:
                if (!(obj instanceof ci8)) {
                    A(pg7Var);
                    break;
                } else {
                    ryb rybVar = ((ci8) obj).a;
                    ((TextView) this.L0).setText(rybVar != null ? rybVar.a : null);
                    break;
                }
            default:
                super.B(pg7Var, obj);
                break;
        }
    }

    public rq3(Context context, smc smcVar, io8 io8Var) {
        FrameLayout frameLayout = new FrameLayout(context);
        super(frameLayout);
        this.K0 = smcVar;
        this.L0 = io8Var;
        this.M0 = frameLayout;
    }

    public rq3(Context context, h87 h87Var) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new n6c(-1, -2));
        kh3 kh3Var = new kh3(context, null);
        int i = a7a.G;
        kh3Var.setId(i);
        kh3Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 16));
        float f = 24;
        kh3Var.setPadding(0, kh3Var.getPaddingTop(), me4.c(12, dh4.c().getDisplayMetrics().density, a24.X(dh4.c().getDisplayMetrics().density * f)), kh3Var.getPaddingBottom());
        frameLayout.addView(kh3Var);
        TextView textView = new TextView(context);
        int i2 = a7a.H;
        textView.setId(i2);
        int iX = a24.X(f * dh4.c().getDisplayMetrics().density);
        textView.setLayoutParams(new FrameLayout.LayoutParams(iX, iX, 8388629));
        textView.setGravity(17);
        textView.setTextSize(1, 16.0f);
        frameLayout.addView(textView);
        super(frameLayout);
        this.K0 = (kh3) frameLayout.findViewById(i);
        this.L0 = (TextView) frameLayout.findViewById(i2);
        a24.Z(frameLayout, 300L, new xv5(this, 14, h87Var));
    }

    public rq3(Context context) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setId(bpb.threads_state_state_view);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setTextSize(18.0f);
        textView.setTextColor(-16777216);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        float f = 5;
        layoutParams2.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        textView2.setLayoutParams(layoutParams2);
        textView2.setTextSize(14.0f);
        textView2.setTextColor(-16776961);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        textView3.setLayoutParams(layoutParams3);
        textView3.setTextSize(14.0f);
        textView3.setTextColor(-16776961);
        linearLayout.addView(textView3);
        super(linearLayout);
        this.K0 = (TextView) linearLayout.getChildAt(0);
        this.L0 = (TextView) linearLayout.getChildAt(1);
        this.M0 = (TextView) linearLayout.getChildAt(2);
    }
}
