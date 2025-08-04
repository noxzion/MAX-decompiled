package one.me.settings;

import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.a34;
import defpackage.a8d;
import defpackage.ac0;
import defpackage.am7;
import defpackage.b8d;
import defpackage.bff;
import defpackage.ck5;
import defpackage.e78;
import defpackage.em;
import defpackage.ez3;
import defpackage.f4d;
import defpackage.f7d;
import defpackage.fm;
import defpackage.g7d;
import defpackage.i41;
import defpackage.j2b;
import defpackage.k77;
import defpackage.khb;
import defpackage.l05;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n4d;
import defpackage.nea;
import defpackage.o4d;
import defpackage.ob7;
import defpackage.pc7;
import defpackage.q9b;
import defpackage.qna;
import defpackage.qr4;
import defpackage.r4d;
import defpackage.rf0;
import defpackage.s4d;
import defpackage.s7d;
import defpackage.s8d;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t4d;
import defpackage.t97;
import defpackage.taf;
import defpackage.u1;
import defpackage.u5b;
import defpackage.udd;
import defpackage.uqc;
import defpackage.urd;
import defpackage.v4d;
import defpackage.v9d;
import defpackage.vfc;
import defpackage.w7d;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.x7d;
import defpackage.xg9;
import defpackage.xs7;
import defpackage.y7d;
import defpackage.yaa;
import defpackage.z7d;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.sections.SectionRecyclerWidget;
import ru.ok.tamtam.nano.Protos;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lone/me/settings/SettingsListScreen;", "Lone/me/sdk/sections/SectionRecyclerWidget;", "Lf7d;", "Lem;", "Llc3;", "Lac0;", "<init>", "()V", "settings-screen_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class SettingsListScreen extends SectionRecyclerWidget implements f7d, em, lc3, ac0 {
    public static final /* synthetic */ k77[] D0 = {new khb(SettingsListScreen.class, "settingsCollapsingContent", "getSettingsCollapsingContent()Lone/me/settings/ui/collapsingtoolbar/SettingsTopBarContent;", 0), wn6.e(m7c.a, SettingsListScreen.class, "settingsPinnedToolbar", "getSettingsPinnedToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0)};
    public fm A0;
    public final g7d B0;
    public final i41 C0;
    public final t97 x0;
    public final t97 y0;
    public final ExecutorService z0;
    public final sy6 o = sy6.d;
    public final t97 X = createViewModelLazy(v4d.class, new wq9(26, new vfc(20)));
    public final n0c Y = viewBinding(yaa.j);
    public final n0c Z = viewBinding(yaa.i);
    public final t97 w0 = ez3.O(3, new u5b(21, this));

    public SettingsListScreen() {
        s7d s7dVar = s7d.a;
        this.x0 = s7dVar.getAccessor().d(qna.class);
        this.y0 = s7dVar.getAccessor().d(xg9.class);
        ExecutorService executorServiceA = ((x4a) s7dVar.getAccessor().c(x4a.class)).a();
        this.z0 = executorServiceA;
        this.B0 = new g7d(this, executorServiceA);
        this.C0 = new i41(executorServiceA, 5);
        t0c t0cVar = p0().E0;
        pc7 pc7VarR = this.lifecycleOwner.R();
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, pc7VarR, ob7Var), new y7d(this, null), 5), getLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().G0, this.lifecycleOwner.R(), ob7Var), new z7d(this, null), 5), getLifecycleScope());
    }

    @Override // defpackage.cm
    public final void U(fm fmVar, int i) {
        if (fmVar == null) {
            return;
        }
        float fAbs = Math.abs(i) / fmVar.getTotalScrollRange();
        ((nea) this.Z.T0(this, D0[1])).setTitleAlpha(fAbs);
        o0().setAlpha(1.0f - fAbs);
    }

    @Override // defpackage.f7d
    public final void W(long j, boolean z) {
    }

    @Override // defpackage.ac0
    public final void a(String str, RectF rectF, Rect rect) {
        v4d v4dVarP0 = p0();
        xs7.E(v4dVarP0.a, ((n3a) v4dVarP0.r()).b(), null, new r4d(rectF, v4dVarP0, str, null), 2);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getO() {
        return this.o;
    }

    @Override // defpackage.f7d
    public final void h(long j) {
        Object next;
        a34 a34Var;
        v4d v4dVarP0 = p0();
        v4dVarP0.getClass();
        f4d.b.getClass();
        Iterator it = f4d.E0.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                next = null;
                break;
            } else {
                next = u1Var.next();
                if (((f4d) next).ordinal() == j) {
                    break;
                }
            }
        }
        f4d f4dVar = (f4d) next;
        switch (f4dVar == null ? -1 : n4d.$EnumSwitchMapping$0[f4dVar.ordinal()]) {
            case -1:
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                w7d.c.getClass();
                a34Var = new a34(":settings/folder-list");
                break;
            case 2:
                w7d.c.getClass();
                a34Var = new a34(":settings/appearance");
                break;
            case 3:
                w7d.c.getClass();
                a34Var = new a34(":settings/notifications");
                break;
            case 4:
                w7d.c.getClass();
                a34Var = new a34(":settings/privacy");
                break;
            case 5:
                w7d.c.getClass();
                a34Var = new a34(":settings/messages");
                break;
            case 6:
                w7d.c.getClass();
                a34Var = new a34(":webview/faq");
                break;
            case 7:
                w7d.c.getClass();
                a34Var = new a34(":settings/dev");
                break;
            case 8:
                w7d.c.getClass();
                a34Var = new a34(":settings/media");
                break;
            case 9:
                w7d.c.getClass();
                a34Var = new a34(":settings/caching");
                break;
            case 10:
                w7d.c.getClass();
                a34Var = new a34(":settings/aboutapp");
                break;
            case 11:
                w7d w7dVar = w7d.c;
                long jO = ((j2b) v4dVarP0.s()).b.o(uqc.c, -1L);
                qr4 qr4Var = bff.c;
                w7dVar.getClass();
                a34Var = new a34(":webapp:root?bot_id=" + jO + "&entry_point=settings");
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                taf.n(v4dVarP0, ((n3a) v4dVarP0.r()).a(), null, new t4d(v4dVarP0, null), 2);
                return;
        }
        taf.o(v4dVarP0.B0, a34Var);
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        v4d v4dVarP0 = p0();
        v4dVarP0.getClass();
        int i2 = yaa.d;
        l05 l05Var = v4dVarP0.B0;
        if (i != i2) {
            if (i == yaa.c) {
                taf.o(l05Var, s8d.b);
                return;
            } else {
                if (i == yaa.b) {
                    v4dVarP0.u();
                    return;
                }
                return;
            }
        }
        Long lT = v4dVarP0.t();
        if (lT != null) {
            long jLongValue = lT.longValue();
            w7d.c.getClass();
            rf0.j(":neuro-avatars?id=" + jLongValue, l05Var);
        }
    }

    @Override // one.me.sdk.sections.SectionRecyclerWidget
    /* renamed from: l0, reason: from getter */
    public final i41 getC0() {
        return this.C0;
    }

    @Override // one.me.sdk.sections.SectionRecyclerWidget
    /* renamed from: m0, reason: from getter */
    public final g7d getB0() {
        return this.B0;
    }

    public final v9d o0() {
        return (v9d) this.Y.T0(this, D0[0]);
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 333) {
            if (i2 == -1) {
                v4d v4dVarP0 = p0();
                xs7.E(v4dVarP0.a, ((n3a) v4dVarP0.r()).b(), null, new o4d(v4dVarP0, intent != null ? intent.getData() : null, null), 2);
                return;
            }
            return;
        }
        if (i == 666 && i2 == -1) {
            if (intent == null) {
                udd.s(SettingsListScreen.class.getName(), "data from ActAvatarCrop is null", null);
                p0().w();
            } else {
                v4d v4dVarP02 = p0();
                xs7.E(v4dVarP02.a, ((n3a) v4dVarP02.r()).b(), null, new s4d(intent, v4dVarP02, null), 2);
            }
        }
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        p0().q();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x7d x7dVar = new x7d(this, 0);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(getContext(), null);
        coordinatorLayout.setId(yaa.f);
        coordinatorLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        urd.B(new q9b(3, null, 1), coordinatorLayout);
        x7dVar.invoke(coordinatorLayout);
        return coordinatorLayout;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 158 && ((qna) this.x0.getValue()).b(strArr)) {
            p0().u();
        }
        p0().q();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        fm fmVar = this.A0;
        if (fmVar != null) {
            fmVar.a(am7.F(this, fmVar, getViewLifecycleOwner()));
        }
        o0().setAvatarClickedListener(new e78(0, p0(), v4d.class, "openUserAvatars", "openUserAvatars()V", 0, 9));
        o0().setNicknameClickListener(new e78(0, p0(), v4d.class, "copyProfileLink", "copyProfileLink()V", 0, 10));
        o0().setUserPhoneClickListener(new e78(0, p0(), v4d.class, "copyUserPhone", "copyUserPhone()V", 0, 11));
        ez3.N(new ck5(wx3.e(p0().B0, this.lifecycleOwner.R(), ob7.X), new b8d(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().C0, this.lifecycleOwner.R(), ob7.o), new a8d(this, null), 5), getLifecycleScope());
    }

    public final v4d p0() {
        return (v4d) this.X.getValue();
    }
}
