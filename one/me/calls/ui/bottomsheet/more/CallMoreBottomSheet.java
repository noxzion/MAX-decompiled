package one.me.calls.ui.bottomsheet.more;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a01;
import defpackage.a24;
import defpackage.ai1;
import defpackage.aj1;
import defpackage.bc;
import defpackage.bh1;
import defpackage.cja;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.eu3;
import defpackage.ez3;
import defpackage.fc1;
import defpackage.gc1;
import defpackage.hc1;
import defpackage.hw4;
import defpackage.hwf;
import defpackage.ic1;
import defpackage.inc;
import defpackage.ix0;
import defpackage.jb5;
import defpackage.jc1;
import defpackage.jjd;
import defpackage.jr;
import defpackage.jx0;
import defpackage.k77;
import defpackage.kb5;
import defpackage.khb;
import defpackage.lg7;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nc1;
import defpackage.o1a;
import defpackage.ob7;
import defpackage.pda;
import defpackage.py0;
import defpackage.qda;
import defpackage.raf;
import defpackage.s;
import defpackage.t97;
import defpackage.u5g;
import defpackage.u81;
import defpackage.urd;
import defpackage.vx0;
import defpackage.w4c;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x2;
import defpackage.x4a;
import defpackage.x54;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import ru.ok.android.externcalls.sdk.Conversation;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/calls/ui/bottomsheet/more/CallMoreBottomSheet;", "Lone/me/sdk/bottomsheet/BaseBottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "Lgc1;", "type", "(Ljava/lang/String;Lgc1;Lx54;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallMoreBottomSheet extends BaseBottomSheetWidget {
    public static final /* synthetic */ k77[] B0 = {new khb(CallMoreBottomSheet.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;", 0), wn6.e(m7c.a, CallMoreBottomSheet.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0)};
    public final fc1 A0;
    public final t97 w0;
    public final t97 x0;
    public final n0c y0;
    public final t97 z0;

    public CallMoreBottomSheet(String str, gc1 gc1Var, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("open_type", gc1Var.name())));
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.y0.T0(this, B0[1])).setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        List listA;
        Conversation conversationA;
        t97 t97Var = this.x0;
        nc1 nc1Var = (nc1) t97Var.getValue();
        aj1 aj1Var = nc1Var.c;
        u81 u81Var = (u81) aj1Var.G0.a.getValue();
        int iOrdinal = nc1Var.b.ordinal();
        if (iOrdinal != 0) {
            boolean z = true;
            if (iOrdinal == 1) {
                boolean z2 = u81Var.g;
                ai1 ai1Var = u81Var.i;
                if (z2) {
                    jx0 jx0Var = cja.a;
                    boolean zIsMeCreatorOrAdmin = (!((kb5) ((jb5) nc1Var.Y.getValue())).p() || (conversationA = ((py0) ((vx0) nc1Var.X.getValue())).d().a()) == null) ? false : conversationA.isMeCreatorOrAdmin();
                    boolean zBooleanValue = ((Boolean) aj1Var.D0.getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) aj1Var.F0.getValue()).booleanValue();
                    raf rafVar = (raf) aj1Var.R0.a.getValue();
                    lg7 lg7VarC = hwf.c();
                    if (u81Var.l && !ai1Var.a()) {
                        z = false;
                    }
                    raf rafVar2 = raf.c;
                    if (rafVar == rafVar2 && z) {
                        lg7VarC.add(cja.m);
                    } else if (rafVar == rafVar2) {
                        lg7VarC.add(cja.l);
                    } else {
                        raf rafVar3 = raf.a;
                        if (rafVar == rafVar3 && z) {
                            lg7VarC.add(cja.k);
                        } else if (rafVar == rafVar3) {
                            lg7VarC.add(cja.j);
                        }
                    }
                    if (zBooleanValue) {
                        cja.a(lg7VarC, ai1Var);
                    }
                    if (zBooleanValue2) {
                        lg7VarC.addAll(cja.b(u81Var.j));
                    }
                    if (zIsMeCreatorOrAdmin) {
                        lg7VarC.add(cja.n);
                    }
                    listA = hwf.a(lg7VarC);
                } else {
                    jx0 jx0Var2 = cja.a;
                    boolean zBooleanValue3 = ((Boolean) aj1Var.E0.getValue()).booleanValue();
                    lg7 lg7VarC2 = hwf.c();
                    if (zBooleanValue3) {
                        cja.a(lg7VarC2, ai1Var);
                    }
                    lg7VarC2.add(cja.b);
                    lg7VarC2.add(cja.a);
                    listA = hwf.a(lg7VarC2);
                }
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                jx0 jx0Var3 = cja.a;
                listA = cja.b(u81Var.j);
            }
        } else {
            listA = hw4.a;
        }
        this.A0.E(listA);
        bc bcVar = ((nc1) t97Var.getValue()).Z;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(bcVar, getViewLifecycleOwner().R(), ob7Var), new hc1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((nc1) t97Var.getValue()).w0, getViewLifecycleOwner().R(), ob7Var), new ic1(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final pda p0() {
        return qda.a;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void v0(FrameLayout frameLayout, LayoutInflater layoutInflater, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View frameLayout2 = new FrameLayout(linearLayout.getContext());
        frameLayout2.setId(o1a.l0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
        layoutParams2.gravity = 49;
        float f = 12;
        layoutParams2.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        layoutParams2.bottomMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout2.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
        frameLayout2.setBackgroundColor(1207959551);
        linearLayout.addView(frameLayout2);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(o1a.j0);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.A0);
        recyclerView.setItemAnimator(null);
        recyclerView.j(new ix0(0));
        linearLayout.addView(recyclerView);
        urd.B(new jc1(3, null, 0), linearLayout);
        frameLayout.addView(linearLayout);
    }

    public CallMoreBottomSheet(Bundle bundle) {
        super(bundle);
        jr jrVar = new jr(inc.class, new inc("default"), Widget.ARG_SCOPE_ID);
        k77 k77Var = B0[0];
        this.w0 = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, aj1.class, null);
        this.x0 = createViewModelLazy(nc1.class, new s(15, new x2(bundle, this, 12)));
        this.y0 = viewBinding(o1a.j0);
        t97 t97VarO = ez3.O(3, new a01(16));
        this.z0 = t97VarO;
        this.A0 = new fc1(new u5g(5, this), (w4c) t97VarO.getValue(), ((x4a) bh1.a.getAccessor().c(x4a.class)).a());
    }
}
