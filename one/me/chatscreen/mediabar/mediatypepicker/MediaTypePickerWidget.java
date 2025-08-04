package one.me.chatscreen.mediabar.mediatypepicker;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.cic;
import defpackage.ck5;
import defpackage.d8;
import defpackage.dm7;
import defpackage.ez3;
import defpackage.gh8;
import defpackage.grd;
import defpackage.hba;
import defpackage.hce;
import defpackage.hh8;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.n3a;
import defpackage.n7c;
import defpackage.ng8;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.oyb;
import defpackage.pae;
import defpackage.qg8;
import defpackage.rg8;
import defpackage.s16;
import defpackage.sl2;
import defpackage.t97;
import defpackage.taf;
import defpackage.tg8;
import defpackage.udd;
import defpackage.vg8;
import defpackage.wg8;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xg8;
import defpackage.xg9;
import defpackage.xs7;
import java.io.Serializable;
import kotlin.Metadata;
import one.me.chatscreen.mediabar.mediatypepicker.MediaTypePickerWidget;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.android.prefs.PmsKey;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lone/me/chatscreen/mediabar/mediatypepicker/MediaTypePickerWidget;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "parentScope", "", ApiProtocol.PARAM_CHAT_ID, "(Ljava/lang/String;JLx54;)V", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class MediaTypePickerWidget extends Widget implements lc3 {
    public static final /* synthetic */ k77[] Y;
    public final xg9 X;
    public final jr a;
    public final jr b;
    public final t97 c;
    public final nl0 o;

    static {
        khb khbVar = new khb(MediaTypePickerWidget.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        Y = new k77[]{khbVar, wn6.e(n7cVar, MediaTypePickerWidget.class, "parentScope", "getParentScope-IluPPks()Ljava/lang/String;", 0), wn6.f(MediaTypePickerWidget.class, "root", "getRoot()Lone/me/chatscreen/mediabar/mediatypepicker/MediaTypePickerButtonsView;", 0, n7cVar)};
    }

    public MediaTypePickerWidget(String str, long j, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("chat_id", Long.valueOf(j))));
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == 1) {
            taf.o(l0().b.b, rg8.a);
            return;
        }
        if (i != 2) {
            return;
        }
        try {
            String str = oyb.g;
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            startActivityForResult(intent, 373);
            xg9.g(this.X, mnc.CHAT_SYSTEM_FILE_VIEWER);
        } catch (ActivityNotFoundException unused) {
            hba hbaVar = new hba(this);
            hbaVar.i(d8.u(getContext(), cic.D1));
            hbaVar.j();
        }
    }

    public final xg8 l0() {
        return (xg8) this.c.getValue();
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        hce hceVar = null;
        hceVar = null;
        if (i != 371) {
            if (i != 373) {
                udd.s("MediaTypePickerWidget", "Unexpected onActivityResult code " + i2, null);
                return;
            } else {
                if (intent == null || (data = intent.getData()) == null) {
                    return;
                }
                xg8 xg8VarL0 = l0();
                xs7.E(xg8VarL0.a, ((n3a) ((pae) xg8VarL0.x0.getValue())).b(), null, new wg8(data, xg8VarL0, null), 2);
                return;
            }
        }
        if (i2 == -1 && intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("ru.ok.tamtam.extra.LOCATION");
            dm7 dm7Var = serializableExtra instanceof dm7 ? (dm7) serializableExtra : null;
            if (dm7Var == null) {
                dm7Var = dm7.Z;
            }
            hceVar = new hce(dm7Var, intent.getLongExtra("ru.ok.tamtam.extra.LIVE", 0L), intent.getLongExtra("ru.ok.tamtam.extra.ZOOM", 0L));
        }
        if (hceVar != null) {
            vg8 vg8Var = l0().b;
            taf.o(vg8Var.b, new tg8(hceVar.a, hceVar.c, hceVar.b));
            taf.o(vg8Var.b, qg8.a);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k77 k77Var = Y[2];
        return (ng8) this.o.getValue();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        grd grdVar = l0().X;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(grdVar, getViewLifecycleOwner().R(), ob7Var), new gh8(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().Y, getViewLifecycleOwner().R(), ob7Var), new hh8(null, this), 5), getViewLifecycleScope());
    }

    public MediaTypePickerWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, "chat_id");
        this.b = new jr(inc.class, Widget.ARG_SCOPE_ID);
        final int i = 0;
        this.c = createViewModelLazy(xg8.class, new js5(23, new s16(this) { // from class: fh8
            public final /* synthetic */ MediaTypePickerWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                MediaTypePickerWidget mediaTypePickerWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = MediaTypePickerWidget.Y;
                        k77 k77Var = k77VarArr[1];
                        vg8 vg8Var = (vg8) mediaTypePickerWidget.m40getSharedViewModelcp94BC8(((inc) mediaTypePickerWidget.b.a(mediaTypePickerWidget)).a, vg8.class, null).getValue();
                        k77 k77Var2 = k77VarArr[0];
                        return new xg8(vg8Var, ((Number) mediaTypePickerWidget.a.a(mediaTypePickerWidget)).longValue());
                    default:
                        k77[] k77VarArr2 = MediaTypePickerWidget.Y;
                        ng8 ng8Var = new ng8(mediaTypePickerWidget.getContext());
                        xg8 xg8VarL0 = mediaTypePickerWidget.l0();
                        xg8VarL0.getClass();
                        lg7 lg7VarC = hwf.c();
                        lg7VarC.add(ah8.a);
                        i22 i22Var = (i22) ((aw2) ((bv2) xg8VarL0.w0.getValue())).m(xg8VarL0.c).a.getValue();
                        t97 t97Var = xg8VarL0.Z;
                        if (i22Var != null) {
                            boolean z = i22Var.b.a != 0;
                            boolean z2 = i22Var.J() && !i22Var.F();
                            vqc vqcVar = (vqc) ((xzc) t97Var.getValue());
                            vqcVar.getClass();
                            if (vqcVar.o(PmsKey.f79moneytransferbotid, 0L) != 0 && z2 && z) {
                                lg7VarC.add(ch8.a);
                            }
                        }
                        vqc vqcVar2 = (vqc) ((xzc) t97Var.getValue());
                        vqcVar2.getClass();
                        if (vqcVar2.m(PmsKey.f103sendlocationenabled, false)) {
                            lg7VarC.add(bh8.a);
                        }
                        lg7VarC.add(yg8.a);
                        lg7VarC.add(zg8.a);
                        ng8Var.setState(hwf.a(lg7VarC));
                        ng8Var.setOnClickListener(new h87(1, mediaTypePickerWidget.l0(), xg8.class, "onButtonClicked", "onButtonClicked(Lone/me/chatscreen/mediabar/mediatypepicker/MediaTypePickerViewState$Button;)V", 0, 1));
                        if (ng8Var.isAttachedToWindow()) {
                            ng8Var.setPadding(ng8Var.getPaddingLeft(), ng8Var.getPaddingTop(), ng8Var.getPaddingRight(), a24.X((nsf.f(null, ng8Var.getRootWindowInsets()).a.f(2).d > 0 ? 2 : 8) * dh4.c().getDisplayMetrics().density));
                        } else {
                            ng8Var.addOnAttachStateChangeListener(new q40(ng8Var, 5, ng8Var));
                        }
                        return ng8Var;
                }
            }
        }));
        final int i2 = 1;
        this.o = binding(new s16(this) { // from class: fh8
            public final /* synthetic */ MediaTypePickerWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                MediaTypePickerWidget mediaTypePickerWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = MediaTypePickerWidget.Y;
                        k77 k77Var = k77VarArr[1];
                        vg8 vg8Var = (vg8) mediaTypePickerWidget.m40getSharedViewModelcp94BC8(((inc) mediaTypePickerWidget.b.a(mediaTypePickerWidget)).a, vg8.class, null).getValue();
                        k77 k77Var2 = k77VarArr[0];
                        return new xg8(vg8Var, ((Number) mediaTypePickerWidget.a.a(mediaTypePickerWidget)).longValue());
                    default:
                        k77[] k77VarArr2 = MediaTypePickerWidget.Y;
                        ng8 ng8Var = new ng8(mediaTypePickerWidget.getContext());
                        xg8 xg8VarL0 = mediaTypePickerWidget.l0();
                        xg8VarL0.getClass();
                        lg7 lg7VarC = hwf.c();
                        lg7VarC.add(ah8.a);
                        i22 i22Var = (i22) ((aw2) ((bv2) xg8VarL0.w0.getValue())).m(xg8VarL0.c).a.getValue();
                        t97 t97Var = xg8VarL0.Z;
                        if (i22Var != null) {
                            boolean z = i22Var.b.a != 0;
                            boolean z2 = i22Var.J() && !i22Var.F();
                            vqc vqcVar = (vqc) ((xzc) t97Var.getValue());
                            vqcVar.getClass();
                            if (vqcVar.o(PmsKey.f79moneytransferbotid, 0L) != 0 && z2 && z) {
                                lg7VarC.add(ch8.a);
                            }
                        }
                        vqc vqcVar2 = (vqc) ((xzc) t97Var.getValue());
                        vqcVar2.getClass();
                        if (vqcVar2.m(PmsKey.f103sendlocationenabled, false)) {
                            lg7VarC.add(bh8.a);
                        }
                        lg7VarC.add(yg8.a);
                        lg7VarC.add(zg8.a);
                        ng8Var.setState(hwf.a(lg7VarC));
                        ng8Var.setOnClickListener(new h87(1, mediaTypePickerWidget.l0(), xg8.class, "onButtonClicked", "onButtonClicked(Lone/me/chatscreen/mediabar/mediatypepicker/MediaTypePickerViewState$Button;)V", 0, 1));
                        if (ng8Var.isAttachedToWindow()) {
                            ng8Var.setPadding(ng8Var.getPaddingLeft(), ng8Var.getPaddingTop(), ng8Var.getPaddingRight(), a24.X((nsf.f(null, ng8Var.getRootWindowInsets()).a.f(2).d > 0 ? 2 : 8) * dh4.c().getDisplayMetrics().density));
                        } else {
                            ng8Var.addOnAttachStateChangeListener(new q40(ng8Var, 5, ng8Var));
                        }
                        return ng8Var;
                }
            }
        });
        this.X = (xg9) sl2.a.getAccessor().c(xg9.class);
    }
}
