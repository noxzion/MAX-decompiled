package one.me.complaintbottomsheet;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.ck5;
import defpackage.djc;
import defpackage.ez3;
import defpackage.gy9;
import defpackage.hk2;
import defpackage.j2b;
import defpackage.j63;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.l63;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.n63;
import defpackage.ob7;
import defpackage.pc7;
import defpackage.pk;
import defpackage.r7e;
import defpackage.rh2;
import defpackage.s16;
import defpackage.s42;
import defpackage.s63;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.u63;
import defpackage.wia;
import defpackage.wx3;
import defpackage.x54;
import kotlin.Metadata;
import one.me.complaintbottomsheet.ComplaintBottomSheet;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/complaintbottomsheet/ComplaintBottomSheet;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "(J)V", "complaint-bottomsheet_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ComplaintBottomSheet extends Widget implements lc3 {
    public static final /* synthetic */ k77[] X;
    public final jr a;
    public final t97 b;
    public final r7e c;
    public final r7e o;

    static {
        khb khbVar = new khb(ComplaintBottomSheet.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        m7c.a.getClass();
        X = new k77[]{khbVar};
    }

    public ComplaintBottomSheet() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        u63 u63Var = (u63) this.b.getValue();
        u63Var.getClass();
        j63[] j63VarArrValues = j63.values();
        j63 j63Var = (i < 0 || i > j63VarArrValues.length + (-1)) ? null : j63VarArrValues[i];
        if (j63Var == null) {
            return;
        }
        gy9 gy9Var = (gy9) ((pk) u63Var.c.getValue());
        long j = u63Var.b;
        if (gy9Var.o(j)) {
            gy9.w(gy9Var, new s42(((j2b) gy9Var.z()).a.n(), j, j63Var));
        }
        taf.o(u63Var.X, s63.a);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.setLayoutParams(new ActionBar.LayoutParams(-1, -1));
        frameLayout.setAlpha(0.0f);
        return frameLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t97 t97Var = this.b;
        t0c t0cVar = ((u63) t97Var.getValue()).o;
        pc7 pc7VarR = getViewLifecycleOwner().R();
        ob7 ob7Var = ob7.o;
        ez3.N(new djc(new n63(wx3.e(t0cVar, pc7VarR, ob7Var), null, this)), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((u63) t97Var.getValue()).X, getViewLifecycleOwner().R(), ob7Var), new l63(null, this), 5), getViewLifecycleScope());
    }

    public /* synthetic */ ComplaintBottomSheet(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }

    public ComplaintBottomSheet(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, "chat_id");
        final int i = 0;
        this.b = createViewModelLazy(u63.class, new rh2(20, new s16(this) { // from class: k63
            public final /* synthetic */ ComplaintBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ComplaintBottomSheet complaintBottomSheet = this.b;
                switch (i) {
                    case 0:
                        k77 k77Var = ComplaintBottomSheet.X[0];
                        return new u63(((Number) complaintBottomSheet.a.a(complaintBottomSheet)).longValue());
                    default:
                        k77[] k77VarArr = ComplaintBottomSheet.X;
                        hba hbaVar = new hba(complaintBottomSheet);
                        hbaVar.f(new vba(phc.A));
                        hbaVar.h(new hge(d4a.b));
                        return hbaVar;
                }
            }
        }));
        this.c = new r7e(new hk2(16));
        final int i2 = 1;
        this.o = new r7e(new s16(this) { // from class: k63
            public final /* synthetic */ ComplaintBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ComplaintBottomSheet complaintBottomSheet = this.b;
                switch (i2) {
                    case 0:
                        k77 k77Var = ComplaintBottomSheet.X[0];
                        return new u63(((Number) complaintBottomSheet.a.a(complaintBottomSheet)).longValue());
                    default:
                        k77[] k77VarArr = ComplaintBottomSheet.X;
                        hba hbaVar = new hba(complaintBottomSheet);
                        hbaVar.f(new vba(phc.A));
                        hbaVar.h(new hge(d4a.b));
                        return hbaVar;
                }
            }
        });
    }

    public ComplaintBottomSheet(long j) {
        this(jjd.j(new wia("chat_id", Long.valueOf(j))));
    }
}
