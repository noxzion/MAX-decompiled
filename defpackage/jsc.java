package defpackage;

import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import android.widget.CheckedTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.mediarouter.app.e;
import androidx.mediarouter.app.f;
import androidx.mediarouter.app.g;
import com.google.android.exoplayer2.ui.TrackSelectionView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;
import one.me.dialogs.share.media.ChatMediaDownloadBottomSheet;
import one.me.profile.ProfileScreen;
import one.me.sdk.permissionhost.PermissionBottomSheet;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class jsc implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jsc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        lb8 lb8Var;
        lb8 lb8Var2;
        Message messageObtain = null;
        messageObtain = null;
        int iMax = 0;
        z = false;
        boolean z = false;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                tsc tscVar = (tsc) obj;
                if (view == tscVar.mSearchButton) {
                    tscVar.onSearchClicked();
                    return;
                }
                if (view == tscVar.mCloseButton) {
                    tscVar.onCloseClicked();
                    return;
                }
                if (view == tscVar.mGoButton) {
                    tscVar.onSubmitQuery();
                    return;
                } else if (view == tscVar.mVoiceButton) {
                    tscVar.onVoiceClicked();
                    return;
                } else {
                    if (view == tscVar.mSearchSrcTextView) {
                        tscVar.forceSuggestionQuery();
                        return;
                    }
                    return;
                }
            case 1:
                ((n7) obj).a();
                return;
            case 2:
                sc scVar = (sc) obj;
                if (view == scVar.k && (message3 = scVar.m) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == scVar.o && (message2 = scVar.q) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == scVar.s && (message = scVar.u) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                scVar.K.obtainMessage(1, scVar.b).sendToTarget();
                return;
            case 3:
                fq0 fq0Var = (fq0) obj;
                if (fq0Var.z0 && fq0Var.isShowing()) {
                    if (!fq0Var.B0) {
                        TypedArray typedArrayObtainStyledAttributes = fq0Var.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        fq0Var.A0 = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        fq0Var.B0 = true;
                    }
                    if (fq0Var.A0) {
                        fq0Var.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((ChatMediaDownloadBottomSheet) obj).r0(true);
                return;
            case 5:
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                int i = materialCalendar.t1;
                if (i == 2) {
                    materialCalendar.g1(1);
                    return;
                } else {
                    if (i == 1) {
                        materialCalendar.g1(2);
                        return;
                    }
                    return;
                }
            case 6:
                ((ab8) obj).dismiss();
                return;
            case 7:
                e eVar = (e) obj;
                jb8 jb8Var = eVar.M0;
                if (jb8Var.L0 != null) {
                    jb8Var.G0.removeMessages(2);
                }
                xb8 xb8Var = eVar.J0;
                jb8 jb8Var2 = eVar.M0;
                jb8Var2.L0 = xb8Var;
                boolean z2 = !view.isActivated();
                if (!z2) {
                    Integer num = (Integer) jb8Var2.M0.get(eVar.J0.c);
                    iMax = num == null ? 1 : Math.max(1, num.intValue());
                }
                eVar.B(z2);
                eVar.L0.setProgress(iMax);
                eVar.J0.j(iMax);
                jb8Var2.G0.sendEmptyMessageDelayed(2, 500L);
                return;
            case 8:
                eb8 eb8Var = (eb8) obj;
                yb8 yb8Var = eb8Var.P0.B0.Y;
                xb8 xb8Var2 = eb8Var.O0;
                yb8Var.getClass();
                if (xb8Var2 == null) {
                    throw new NullPointerException("route must not be null");
                }
                yb8.b();
                ub8 ub8VarC = yb8.c();
                if (!(ub8VarC.s instanceof mb8)) {
                    throw new IllegalStateException("There is no currently selected dynamic group route.");
                }
                x3a x3aVarB = ub8VarC.r.b(xb8Var2);
                if (x3aVarB != null && (lb8Var = (lb8) x3aVarB.b) != null && lb8Var.e) {
                    ((mb8) ub8VarC.s).o(Collections.singletonList(xb8Var2.b));
                }
                eb8Var.K0.setVisibility(4);
                eb8Var.L0.setVisibility(0);
                return;
            case 9:
                g gVar = (g) obj;
                boolean z3 = !gVar.D(gVar.J0);
                boolean zE = gVar.J0.e();
                hb8 hb8Var = gVar.W0;
                if (z3) {
                    yb8 yb8Var2 = hb8Var.B0.Y;
                    xb8 xb8Var3 = gVar.J0;
                    yb8Var2.getClass();
                    if (xb8Var3 == null) {
                        throw new NullPointerException("route must not be null");
                    }
                    yb8.b();
                    ub8 ub8VarC2 = yb8.c();
                    if (!(ub8VarC2.s instanceof mb8)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    x3a x3aVarB2 = ub8VarC2.r.b(xb8Var3);
                    if (Collections.unmodifiableList(ub8VarC2.r.u).contains(xb8Var3) || x3aVarB2 == null || !x3aVarB2.A()) {
                        xb8Var3.toString();
                    } else {
                        ((mb8) ub8VarC2.s).m(xb8Var3.b);
                    }
                } else {
                    yb8 yb8Var3 = hb8Var.B0.Y;
                    xb8 xb8Var4 = gVar.J0;
                    yb8Var3.getClass();
                    if (xb8Var4 == null) {
                        throw new NullPointerException("route must not be null");
                    }
                    yb8.b();
                    ub8 ub8VarC3 = yb8.c();
                    if (!(ub8VarC3.s instanceof mb8)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    x3a x3aVarB3 = ub8VarC3.r.b(xb8Var4);
                    if (!Collections.unmodifiableList(ub8VarC3.r.u).contains(xb8Var4) || x3aVarB3 == null || ((lb8Var2 = (lb8) x3aVarB3.b) != null && !lb8Var2.c)) {
                        xb8Var4.toString();
                    } else if (Collections.unmodifiableList(ub8VarC3.r.u).size() > 1) {
                        ((mb8) ub8VarC3.s).n(xb8Var4.b);
                    }
                }
                gVar.F(z3, !zE);
                if (zE) {
                    List listUnmodifiableList = Collections.unmodifiableList(hb8Var.B0.x0.u);
                    for (xb8 xb8Var5 : Collections.unmodifiableList(gVar.J0.u)) {
                        if (listUnmodifiableList.contains(xb8Var5) != z3) {
                            e eVar2 = (e) hb8Var.B0.K0.get(xb8Var5.c);
                            if (eVar2 instanceof g) {
                                ((g) eVar2).F(z3, true);
                            }
                        }
                    }
                }
                xb8 xb8Var6 = gVar.J0;
                jb8 jb8Var3 = hb8Var.B0;
                List listUnmodifiableList2 = Collections.unmodifiableList(jb8Var3.x0.u);
                int iMax2 = Math.max(1, listUnmodifiableList2.size());
                if (xb8Var6.e()) {
                    Iterator it = Collections.unmodifiableList(xb8Var6.u).iterator();
                    while (it.hasNext()) {
                        if (listUnmodifiableList2.contains((xb8) it.next()) != z3) {
                            iMax2 += z3 ? 1 : -1;
                        }
                    }
                } else {
                    iMax2 += z3 ? 1 : -1;
                }
                jb8 jb8Var4 = hb8Var.B0;
                boolean z4 = jb8Var4.h1 && Collections.unmodifiableList(jb8Var4.x0.u).size() > 1;
                boolean z5 = jb8Var3.h1 && iMax2 >= 2;
                if (z4 != z5) {
                    b7c b7cVarM = jb8Var3.H0.M(0);
                    if (b7cVarM instanceof f) {
                        f fVar = (f) b7cVarM;
                        hb8Var.C(fVar.a, z5 ? fVar.O0 : 0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((PermissionBottomSheet) obj).r0(true);
                return;
            case 11:
                k77[] k77VarArr = ProfileScreen.H0;
                fgb fgbVarQ0 = ((ProfileScreen) obj).q0();
                l5b l5bVar = (l5b) fgbVarQ0.R0.getValue();
                List list = l5bVar != null ? l5bVar.c : null;
                h5b h5bVar = fgbVarQ0.T0;
                if (list != null) {
                    a34 a34VarX = h5bVar.x();
                    if (a34VarX != null) {
                        taf.o(fgbVarQ0.F0, a34VarX);
                        return;
                    }
                    return;
                }
                if (h5bVar.b()) {
                    q5b q5bVar = (q5b) fgbVarQ0.L0.getValue();
                    q5bVar.getClass();
                    hge hgeVar = new hge(l8a.Z);
                    lg7 lg7VarC = hwf.c();
                    lg7VarC.add(new kc3(j8a.o, new hge(l8a.b0), 3, false));
                    lg7VarC.add(new kc3(j8a.n, new hge(l8a.a0), 3, false));
                    lg7VarC.add(q5bVar.b());
                    taf.o(fgbVarQ0.E0, new xeb(hgeVar, null, hwf.a(lg7VarC), null));
                    return;
                }
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((RecordExitBottomSheet) obj).r0(true);
                return;
            case 13:
                rle rleVar = ((Toolbar) obj).e1;
                ul8 ul8Var = rleVar != null ? rleVar.b : null;
                if (ul8Var != null) {
                    ul8Var.collapseActionView();
                    return;
                }
                return;
            default:
                TrackSelectionView trackSelectionView = (TrackSelectionView) obj;
                CheckedTextView checkedTextView = trackSelectionView.a;
                SparseArray sparseArray = trackSelectionView.c;
                CheckedTextView checkedTextView2 = trackSelectionView.b;
                if (view == checkedTextView) {
                    trackSelectionView.x0 = true;
                    sparseArray.clear();
                } else {
                    if (view != checkedTextView2) {
                        trackSelectionView.x0 = false;
                        Object tag = view.getTag();
                        tag.getClass();
                        wn6.o(tag);
                        throw null;
                    }
                    trackSelectionView.x0 = false;
                    sparseArray.clear();
                }
                trackSelectionView.a.setChecked(trackSelectionView.x0);
                if (!trackSelectionView.x0 && sparseArray.size() == 0) {
                    z = true;
                }
                checkedTextView2.setChecked(z);
                throw null;
        }
    }
}
