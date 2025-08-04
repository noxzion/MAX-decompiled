package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.profileedit.ProfileEditScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class r9b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileEditScreen Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9b(ProfileEditScreen profileEditScreen, View view, Continuation continuation) {
        super(2, continuation);
        this.Y = profileEditScreen;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        r9b r9bVar = (r9b) n((x7b) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        r9bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        r9b r9bVar = new r9b(this.Y, this.Z, continuation);
        r9bVar.X = obj;
        return r9bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        x7b x7bVar = (x7b) this.X;
        k77[] k77VarArr = ProfileEditScreen.C0;
        ProfileEditScreen profileEditScreen = this.Y;
        profileEditScreen.getClass();
        k77[] k77VarArr2 = ProfileEditScreen.C0;
        k77 k77Var = k77VarArr2[4];
        n0c n0cVar = profileEditScreen.y0;
        ((mz9) n0cVar.T0(profileEditScreen, k77Var)).setAvatarUrl(x7bVar.a);
        mz9 mz9Var = (mz9) n0cVar.T0(profileEditScreen, k77VarArr2[4]);
        CharSequence charSequence = x7bVar.d;
        if (charSequence == null) {
            charSequence = "";
        }
        mz9Var.g(new ub0(charSequence, x7bVar.b), true);
        ((mz9) n0cVar.T0(profileEditScreen, k77VarArr2[4])).setAddBadgeVisibility(x7bVar.f);
        int iT = hr1.t(x7bVar.g);
        boolean z = x7bVar.e;
        if (iT == 0) {
            nl0 nl0Var = profileEditScreen.B0;
            if (!nl0Var.a()) {
                ((ViewGroup) this.Z).addView((View) nl0Var.getValue());
            }
            OneMeButton oneMeButton = (OneMeButton) nl0Var.getValue();
            oneMeButton.setVisibility(z ? 0 : 8);
            int iX = z ? (a24.X(12 * dh4.c().getDisplayMetrics().density) * 2) + oneMeButton.getMeasuredHeight() : 0;
            RecyclerView recyclerView = (RecyclerView) profileEditScreen.Z.T0(profileEditScreen, k77VarArr2[1]);
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), iX);
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            if (z) {
                profileEditScreen.l0().setRightActions(new xda(new l9b(profileEditScreen, 5)));
            } else {
                profileEditScreen.l0().setRightActions(yda.a);
            }
        }
        return jue.a;
    }
}
