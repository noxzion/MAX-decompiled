package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.inviteactions.invitebyqr.InviteByQrBottomSheet;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class z9 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Object Y;
    public /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z9(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                z9 z9Var = new z9(3, (Continuation) obj3, 0);
                z9Var.Z = (AppCompatEditText) obj;
                z9Var.Y = (pda) obj2;
                jue jueVar = jue.a;
                z9Var.o(jueVar);
                return jueVar;
            case 1:
                z9 z9Var2 = new z9((BaseBottomSheetWidget) this.Z, (Continuation) obj3, 1);
                z9Var2.Y = (pda) obj2;
                jue jueVar2 = jue.a;
                z9Var2.o(jueVar2);
                return jueVar2;
            case 2:
                z9 z9Var3 = new z9(3, (Continuation) obj3, 2);
                z9Var3.Z = (Long) obj;
                z9Var3.Y = (zw3) obj2;
                return z9Var3.o(jue.a);
            case 3:
                z9 z9Var4 = new z9((ri2) this.Z, (Continuation) obj3, 3);
                z9Var4.Y = (pda) obj2;
                jue jueVar3 = jue.a;
                z9Var4.o(jueVar3);
                return jueVar3;
            case 4:
                z9 z9Var5 = new z9(3, (Continuation) obj3, 4);
                z9Var5.Z = (hp2) obj;
                z9Var5.Y = (yrc) obj2;
                return z9Var5.o(jue.a);
            case 5:
                z9 z9Var6 = new z9(3, (Continuation) obj3, 5);
                z9Var6.Z = (xe4) obj;
                z9Var6.Y = (pda) obj2;
                jue jueVar4 = jue.a;
                z9Var6.o(jueVar4);
                return jueVar4;
            case 6:
                z9 z9Var7 = new z9(this.Y, (Continuation) obj3, 6, false);
                z9Var7.Z = (Throwable) obj2;
                jue jueVar5 = jue.a;
                z9Var7.o(jueVar5);
                return jueVar5;
            case 7:
                z9 z9Var8 = new z9(3, (Continuation) obj3, 7);
                z9Var8.Z = (hq2) obj;
                z9Var8.Y = (List) obj2;
                return z9Var8.o(jue.a);
            case 8:
                z9 z9Var9 = new z9(this.Y, (Continuation) obj3, 8, false);
                z9Var9.Z = (TextView) obj;
                jue jueVar6 = jue.a;
                z9Var9.o(jueVar6);
                return jueVar6;
            case 9:
                z9 z9Var10 = new z9(3, (Continuation) obj3, 9);
                z9Var10.Z = (jx3) obj;
                z9Var10.Y = (pda) obj2;
                jue jueVar7 = jue.a;
                z9Var10.o(jueVar7);
                return jueVar7;
            case 10:
                z9 z9Var11 = new z9(3, (Continuation) obj3, 10);
                z9Var11.Z = (x7b) obj;
                z9Var11.Y = (List) obj2;
                return z9Var11.o(jue.a);
            case 11:
                z9 z9Var12 = new z9((ev4) this.Z, (Context) this.Y, (Continuation) obj3, 11);
                jue jueVar8 = jue.a;
                z9Var12.o(jueVar8);
                return jueVar8;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                z9 z9Var13 = new z9((uh5) this.Z, (Continuation) obj3, 12);
                z9Var13.Y = (pda) obj2;
                jue jueVar9 = jue.a;
                z9Var13.o(jueVar9);
                return jueVar9;
            case 13:
                z9 z9Var14 = new z9((xp5) this.Z, (Continuation) obj3, 13);
                z9Var14.Y = (pda) obj2;
                jue jueVar10 = jue.a;
                z9Var14.o(jueVar10);
                return jueVar10;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                z9 z9Var15 = new z9(3, (Continuation) obj3, 14);
                z9Var15.Z = (ConstraintLayout) obj;
                z9Var15.Y = (pda) obj2;
                jue jueVar11 = jue.a;
                z9Var15.o(jueVar11);
                return jueVar11;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                z9 z9Var16 = new z9(3, (Continuation) obj3, 15);
                z9Var16.Z = (flb) obj;
                z9Var16.Y = (pda) obj2;
                jue jueVar12 = jue.a;
                z9Var16.o(jueVar12);
                return jueVar12;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                z9 z9Var17 = new z9((InviteByQrBottomSheet) this.Z, (Continuation) obj3, 16);
                z9Var17.Y = (pda) obj2;
                jue jueVar13 = jue.a;
                z9Var17.o(jueVar13);
                return jueVar13;
            case LangUtils.HASH_SEED /* 17 */:
                z9 z9Var18 = new z9((k97) this.Z, (Continuation) obj3, 17);
                z9Var18.Y = (pda) obj2;
                jue jueVar14 = jue.a;
                z9Var18.o(jueVar14);
                return jueVar14;
            case 18:
                z9 z9Var19 = new z9(3, (Continuation) obj3, 18);
                z9Var19.Z = (fb7) obj;
                z9Var19.Y = (pda) obj2;
                jue jueVar15 = jue.a;
                z9Var19.o(jueVar15);
                return jueVar15;
            case 19:
                z9 z9Var20 = new z9(3, (Continuation) obj3, 19);
                z9Var20.Z = (Long) obj;
                z9Var20.Y = (String) obj2;
                return z9Var20.o(jue.a);
            case 20:
                z9 z9Var21 = new z9((GradientDrawable) this.Z, (Continuation) obj3, 20);
                z9Var21.Y = (pda) obj2;
                jue jueVar16 = jue.a;
                z9Var21.o(jueVar16);
                return jueVar16;
            case 21:
                z9 z9Var22 = new z9((gt8) this.Z, (View) this.Y, (Continuation) obj3, 21);
                jue jueVar17 = jue.a;
                z9Var22.o(jueVar17);
                return jueVar17;
            case 22:
                z9 z9Var23 = new z9(3, (Continuation) obj3, 22);
                z9Var23.Z = (i22) obj;
                z9Var23.Y = (tw8) obj2;
                return z9Var23.o(jue.a);
            case 23:
                z9 z9Var24 = new z9(this.Y, (Continuation) obj3, 23, false);
                z9Var24.Z = (EndlessRecyclerView2) obj;
                jue jueVar18 = jue.a;
                z9Var24.o(jueVar18);
                return jueVar18;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                z9 z9Var25 = new z9(3, (Continuation) obj3, 24);
                z9Var25.Z = (add) obj;
                z9Var25.Y = (pda) obj2;
                jue jueVar19 = jue.a;
                z9Var25.o(jueVar19);
                return jueVar19;
            case 25:
                z9 z9Var26 = new z9(3, (Continuation) obj3, 25);
                z9Var26.Z = (jwc) obj;
                z9Var26.Y = (fxa) obj2;
                return z9Var26.o(jue.a);
            case 26:
                z9 z9Var27 = new z9(this.Y, (Continuation) obj3, 26, false);
                z9Var27.Z = (p4a) obj;
                jue jueVar20 = jue.a;
                z9Var27.o(jueVar20);
                return jueVar20;
            case 27:
                z9 z9Var28 = new z9(3, (Continuation) obj3, 27);
                z9Var28.Z = (aba) obj;
                z9Var28.Y = (pda) obj2;
                jue jueVar21 = jue.a;
                z9Var28.o(jueVar21);
                return jueVar21;
            case 28:
                z9 z9Var29 = new z9(3, (Continuation) obj3, 28);
                z9Var29.Z = (y49) obj;
                z9Var29.Y = (pda) obj2;
                jue jueVar22 = jue.a;
                z9Var29.o(jueVar22);
                return jueVar22;
            default:
                z9 z9Var30 = new z9(3, (Continuation) obj3, 29);
                z9Var30.Z = (c8a) obj;
                z9Var30.Y = (pda) obj2;
                jue jueVar23 = jue.a;
                z9Var30.o(jueVar23);
                return jueVar23;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                AppCompatEditText appCompatEditText = (AppCompatEditText) this.Z;
                pda pdaVar = (pda) this.Y;
                appCompatEditText.setTextColor(pdaVar.getText().e);
                appCompatEditText.setBackgroundColor(pdaVar.b().j);
                break;
            case 1:
                wx3.H(obj);
                pda pdaVar2 = (pda) this.Y;
                BaseBottomSheetWidget baseBottomSheetWidget = (BaseBottomSheetWidget) this.Z;
                pda pdaVarP0 = baseBottomSheetWidget.p0();
                if (pdaVarP0 != null) {
                    pdaVar2 = pdaVarP0;
                }
                baseBottomSheetWidget.o0().setBackground(new ColorDrawable(pdaVar2.b().f));
                break;
            case 2:
                wx3.H(obj);
                Long l = (Long) this.Z;
                if (((zw3) this.Y).j instanceof z55) {
                }
                break;
            case 3:
                wx3.H(obj);
                pda pdaVar3 = (pda) this.Y;
                ri2 ri2Var = (ri2) this.Z;
                ri2Var.J0.onThemeChanged(pdaVar3);
                t97 t97Var = ri2Var.K0;
                if (t97Var.a()) {
                    ((TextView) t97Var.getValue()).setTextColor(pdaVar3.getText().b);
                }
                break;
            case 4:
                wx3.H(obj);
                break;
            case 5:
                wx3.H(obj);
                ((xe4) this.Z).onThemeChanged((pda) this.Y);
                break;
            case 6:
                wx3.H(obj);
                Throwable th = (Throwable) this.Z;
                if (!(th instanceof CancellationException)) {
                    udd.s(((bt2) this.Y).N0, "observeChatsAndPresences fail", th);
                }
                break;
            case 7:
                wx3.H(obj);
                break;
            case 8:
                wx3.H(obj);
                TextView textView = (TextView) this.Z;
                Integer num = ((pq3) this.Y).c;
                s59 s59Var = km4.y0;
                if (num != null) {
                    i = s59Var.r(textView).i(num.intValue());
                } else {
                    i = s59Var.r(textView).getText().e;
                }
                textView.setTextColor(i);
                break;
            case 9:
                wx3.H(obj);
                jx3 jx3Var = (jx3) this.Z;
                pda pdaVar4 = (pda) this.Y;
                jx3Var.b.setTextColor(pdaVar4.getText().e);
                EditText editText = jx3Var.b;
                editText.setHintTextColor(pdaVar4.getText().h);
                editText.setBackground(null);
                jx3Var.c.setTextColor(pdaVar4.getText().f);
                jx3Var.setBackgroundColor(pdaVar4.b().a.h);
                break;
            case 10:
                wx3.H(obj);
                break;
            case 11:
                wx3.H(obj);
                ev4 ev4Var = (ev4) this.Z;
                js.D(ev4Var.J0, km4.y0.n((Context) this.Y).g().b().a.g);
                hx1 hx1Var = ev4Var.N0;
                if (hx1Var != null) {
                    ev4Var.F(hx1Var.c);
                }
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                wx3.H(obj);
                pda pdaVar5 = (pda) this.Y;
                uh5 uh5Var = (uh5) this.Z;
                AppCompatEditText appCompatEditText2 = uh5Var.J0;
                appCompatEditText2.setTextColor(pdaVar5.getText().e);
                appCompatEditText2.setHintTextColor(pdaVar5.getText().h);
                appCompatEditText2.setBackgroundColor(pdaVar5.b().f);
                t97 t97Var2 = uh5Var.K0;
                if (t97Var2.a()) {
                    ((AppCompatTextView) t97Var2.getValue()).setTextColor(pdaVar5.getText().b);
                }
                break;
            case 13:
                wx3.H(obj);
                ((xp5) this.Z).J0.onThemeChanged((pda) this.Y);
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                wx3.H(obj);
                ((ConstraintLayout) this.Z).setBackgroundColor(((pda) this.Y).b().i);
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                wx3.H(obj);
                flb flbVar = (flb) this.Z;
                pda pdaVar6 = (pda) this.Y;
                flbVar.setBackgroundColor(km4.y0.r(flbVar).a().d().a.a);
                flbVar.onThemeChanged(pdaVar6);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                wx3.H(obj);
                pda pdaVar7 = (pda) this.Y;
                InviteByQrBottomSheet inviteByQrBottomSheet = (InviteByQrBottomSheet) this.Z;
                InviteByQrBottomSheet.z0(inviteByQrBottomSheet).setTextColor(pdaVar7.getText().e);
                InviteByQrBottomSheet.A0(inviteByQrBottomSheet).setTextColor(pdaVar7.getText().f);
                break;
            case LangUtils.HASH_SEED /* 17 */:
                wx3.H(obj);
                pda pdaVar8 = (pda) this.Y;
                k97 k97Var = (k97) this.Z;
                AppCompatEditText appCompatEditText3 = k97Var.J0;
                appCompatEditText3.setTextColor(pdaVar8.getText().e);
                appCompatEditText3.setHintTextColor(pdaVar8.getText().h);
                appCompatEditText3.setBackgroundColor(pdaVar8.b().f);
                t97 t97Var3 = k97Var.K0;
                if (t97Var3.a()) {
                    ((AppCompatTextView) t97Var3.getValue()).setTextColor(pdaVar8.getText().b);
                }
                break;
            case 18:
                wx3.H(obj);
                ((fb7) this.Z).c.setImageTintList(ColorStateList.valueOf(((pda) this.Y).getText().e));
                break;
            case 19:
                wx3.H(obj);
                Long l2 = (Long) this.Z;
                String str = (String) this.Y;
                if (l2 != null && l2.longValue() == -1) {
                    str = null;
                }
                if (str != null) {
                    break;
                }
                break;
            case 20:
                wx3.H(obj);
                ((pda) this.Y).b();
                js.D((GradientDrawable) this.Z, -1728053248);
                break;
            case 21:
                wx3.H(obj);
                gt8 gt8Var = (gt8) this.Z;
                ht8 ht8Var = gt8Var.L0;
                if (ht8Var != null) {
                    boolean zB = ir0.b(ht8Var.a & 2080374784);
                    jo2 jo2VarA = km4.y0.r((View) this.Y).a();
                    gt8Var.a(jo2VarA.a(zB));
                    gt8Var.e(jo2VarA.o());
                }
                break;
            case 22:
                wx3.H(obj);
                break;
            case 23:
                wx3.H(obj);
                EndlessRecyclerView2 endlessRecyclerView2 = (EndlessRecyclerView2) this.Z;
                ryd rydVar = ((MessagesListWidget) this.Y).L0;
                if (rydVar != null) {
                    rydVar.j();
                }
                endlessRecyclerView2.Y();
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                wx3.H(obj);
                add addVar = (add) this.Z;
                pda pdaVar9 = (pda) this.Y;
                c9 c9Var = new c9(21);
                wcd wcdVar = (wcd) c9Var.b;
                wcdVar.k = false;
                wcdVar.i = 0.0f;
                c9Var.s(pdaVar9.b().j);
                wcdVar.d = pdaVar9.b().i;
                c9Var.r();
                c9Var.v(a24.X(86 * dh4.c().getDisplayMetrics().density));
                addVar.a(c9Var.i());
                break;
            case 25:
                wx3.H(obj);
                break;
            case 26:
                wx3.H(obj);
                p4a p4aVar = (p4a) this.Z;
                km4 km4VarN = km4.y0.n((Context) this.Y);
                pda currentTheme = p4aVar.getCurrentTheme();
                km4VarN.getClass();
                km4.c(p4aVar, currentTheme);
                break;
            case 27:
                wx3.H(obj);
                aba abaVar = (aba) this.Z;
                ((pda) this.Y).f().b.getClass();
                abaVar.x0 = 687865856;
                break;
            case 28:
                wx3.H(obj);
                ((y49) this.Z).setBackground(new RippleDrawable(ColorStateList.valueOf(((pda) this.Y).c().a.c), null, new ColorDrawable(-65536)));
                break;
            default:
                wx3.H(obj);
                ((c8a) this.Z).setBackground(new RippleDrawable(ColorStateList.valueOf(((pda) this.Y).c().a.c), null, new ColorDrawable(-65536)));
                break;
        }
        return jue.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z9(chd chdVar, Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = chdVar;
        this.Y = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z9(Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z9(Object obj, Continuation continuation, int i, boolean z) {
        super(3, continuation);
        this.X = i;
        this.Y = obj;
    }
}
