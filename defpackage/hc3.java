package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class hc3 extends RecyclerView implements mhe, cx6 {
    public static final /* synthetic */ k77[] g2 = {new hc9(hc3.class, "state", "getState()Lone/me/sdk/codeinput/ConfirmSmsInputView$State;"), c3d.g(m7c.a, hc3.class, "countCells", "getCountCells()I")};
    public boolean Z1;
    public dc3 a2;
    public final fc3 b2;
    public s16 c2;
    public final fc3 d2;
    public u16 e2;
    public final vkd f2;

    public hc3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z1 = true;
        ec3 ec3Var = ec3.SUCCESS;
        this.b2 = new fc3(this, 0);
        this.c2 = new cc3(context, 0);
        this.d2 = new fc3(this, 1);
        this.f2 = new vkd(paf.b(this));
        setLayoutManager(new LinearLayoutManager(0, false));
        j(new iq(4));
    }

    public static ArrayList G0(hc3 hc3Var) {
        hc3Var.getClass();
        ArrayList arrayList = new ArrayList();
        int childCount = hc3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hx6 hx6VarH0 = hc3Var.H0(i);
            if (hx6VarH0 != null) {
                arrayList.add(hx6VarH0);
            }
        }
        return arrayList;
    }

    private final hx6 getFirstEmptyInputController() {
        Object next;
        Iterator it = G0(this).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((jkd) ((hx6) next)).A().length() == 0) {
                break;
            }
        }
        return (hx6) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInputsEnabled(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            hx6 hx6VarH0 = H0(i);
            if (hx6VarH0 != null) {
                jkd jkdVar = (jkd) hx6VarH0;
                bc3 bc3Var = jkdVar.L0;
                if (!z && ((Boolean) jkdVar.M0.Y.invoke()).booleanValue()) {
                    bm3.r(bc3Var);
                }
                bc3Var.setClickable(z);
                bc3Var.setFocusable(z);
                bc3Var.setFocusableInTouchMode(z);
            }
        }
    }

    public final hx6 H0(int i) {
        Object objM = M(i);
        if (objM instanceof hx6) {
            return (hx6) objM;
        }
        return null;
    }

    public final boolean I0(int i) {
        return i >= 0 && i <= getCountCells();
    }

    public final void J0(int i, String str) {
        if (I0(i) && I0(str.length())) {
            int length = str.length();
            for (int i2 = i; i2 < length; i2++) {
                int i3 = i2 - i;
                hx6 hx6VarH0 = H0(i2);
                if (hx6VarH0 != null) {
                    ((jkd) hx6VarH0).B(String.valueOf(h0e.W(i3, str)));
                }
            }
        }
    }

    public final boolean K0() {
        hx6 firstEmptyInputController = getFirstEmptyInputController();
        Boolean boolValueOf = firstEmptyInputController != null ? Boolean.valueOf(((jkd) firstEmptyInputController).L0.requestFocus()) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void L0() {
        hx6 firstEmptyInputController = getFirstEmptyInputController();
        if (firstEmptyInputController != null) {
            bm3.H(((jkd) firstEmptyInputController).L0);
        }
    }

    public final int getCountCells() {
        k77 k77Var = g2[1];
        return ((Number) this.d2.b).intValue();
    }

    public final boolean getDisableInputsForError() {
        return this.Z1;
    }

    public final dc3 getListener() {
        return this.a2;
    }

    public final u16 getOnAnimationEnded() {
        return this.e2;
    }

    public final ec3 getState() {
        k77 k77Var = g2[0];
        return (ec3) this.b2.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        vkd vkdVar = this.f2;
        vkdVar.b();
        k77[] k77VarArr = vkd.e;
        k77 k77Var = k77VarArr[1];
        e3 e3Var = vkdVar.d;
        g37 g37Var = (g37) e3Var.T0(vkdVar, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(vkdVar, k77VarArr[1], null);
        super.onDetachedFromWindow();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        int i = km4.y0.r(this).i(getState().a);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            hx6 hx6VarH0 = H0(i2);
            if (hx6VarH0 != null) {
                bc3 bc3Var = ((jkd) hx6VarH0).L0;
                bc3 bc3Var2 = bc3Var instanceof mhe ? bc3Var : null;
                if (bc3Var2 != null) {
                    bc3Var2.onThemeChanged(pdaVar);
                }
                bc3Var.setTextColor(i);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        return K0();
    }

    public final void setCountCells(int i) {
        this.d2.o1(this, g2[1], Integer.valueOf(i));
    }

    public final void setDisableInputsForError(boolean z) {
        this.Z1 = z;
    }

    public final void setKeyboardOpen(s16 s16Var) {
        this.c2 = s16Var;
    }

    public final void setListener(dc3 dc3Var) {
        this.a2 = dc3Var;
    }

    public final void setOnAnimationEnded(u16 u16Var) {
        this.e2 = u16Var;
    }

    public final void setSecure(boolean z) {
        f6c adapter = getAdapter();
        kkd kkdVar = adapter instanceof kkd ? (kkd) adapter : null;
        if (kkdVar != null) {
            kkdVar.Z.o1(kkdVar, kkd.w0[0], Boolean.valueOf(z));
        }
    }

    public final void setState(ec3 ec3Var) {
        this.b2.o1(this, g2[0], ec3Var);
    }
}
