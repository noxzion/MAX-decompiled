package defpackage;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.profileedit.screens.memberpermissions.ProfileMemberPermissionsScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class wcb implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ProfileMemberPermissionsScreen b;

    public /* synthetic */ wcb(ProfileMemberPermissionsScreen profileMemberPermissionsScreen, int i) {
        this.a = i;
        this.b = profileMemberPermissionsScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = 1;
        jue jueVar = jue.a;
        ProfileMemberPermissionsScreen profileMemberPermissionsScreen = this.b;
        switch (this.a) {
            case 0:
                LinearLayout linearLayout = (LinearLayout) obj;
                int i2 = ProfileMemberPermissionsScreen.o;
                nea neaVar = new nea(linearLayout.getContext(), 6);
                neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                neaVar.setTitle(i8a.H1);
                neaVar.setForm(fea.a);
                neaVar.setTextShimmerEnabled(false);
                neaVar.setLeftActions(new vda(new wcb(profileMemberPermissionsScreen, i)));
                linearLayout.addView(neaVar);
                RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
                recyclerView.setLayoutParams(new re3(-1, -1));
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager());
                recyclerView.setClipToPadding(false);
                recyclerView.setPaddingRelative(recyclerView.getPaddingStart(), a24.X(16 * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingEnd(), recyclerView.getPaddingBottom());
                recyclerView.setAdapter(profileMemberPermissionsScreen.c);
                recyclerView.setItemAnimator(null);
                ub9 ub9Var = gz6.a;
                ub9 ub9Var2 = new ub9(1);
                ub9Var2.g(2048);
                recyclerView.j(new qtc(km4.y0.r(recyclerView), new w48(profileMemberPermissionsScreen, 21, ub9Var2), null, 12));
                float f = 6;
                int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
                int i3 = zy6.a;
                rb9 rb9Var = new rb9();
                rb9Var.e(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 0);
                rb9Var.e(2048, iX);
                int iX2 = a24.X(f * dh4.c().getDisplayMetrics().density);
                rb9 rb9Var2 = new rb9();
                rb9Var2.e(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 0);
                rb9Var2.e(2048, iX2);
                int iX3 = a24.X(12 * dh4.c().getDisplayMetrics().density);
                int iX4 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                rb9 rb9Var3 = new rb9();
                rb9Var3.e(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, iX3);
                rb9Var3.e(2048, iX4);
                recyclerView.j(new ku7(rb9Var3, rb9Var, rb9Var2, 0));
                linearLayout.addView(recyclerView);
                break;
            default:
                int i4 = ProfileMemberPermissionsScreen.o;
                jdb jdbVarL0 = profileMemberPermissionsScreen.l0();
                jdbVarL0.getClass();
                taf.o(jdbVarL0.B0, v03.b);
                break;
        }
        return jueVar;
    }
}
