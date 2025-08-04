package one.me.chats.picker.contacts;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.ck5;
import defpackage.d5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.f03;
import defpackage.f2a;
import defpackage.fea;
import defpackage.gw2;
import defpackage.h2a;
import defpackage.hge;
import defpackage.hq0;
import defpackage.hrd;
import defpackage.j54;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.lta;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.mua;
import defpackage.nea;
import defpackage.nl1;
import defpackage.ob7;
import defpackage.ok3;
import defpackage.otf;
import defpackage.pae;
import defpackage.qw4;
import defpackage.rg9;
import defpackage.s0a;
import defpackage.s9;
import defpackage.so3;
import defpackage.t97;
import defpackage.to3;
import defpackage.tp2;
import defpackage.u0a;
import defpackage.uo3;
import defpackage.urd;
import defpackage.v0a;
import defpackage.wda;
import defpackage.wia;
import defpackage.wx3;
import defpackage.xo3;
import defpackage.zqd;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/chats/picker/contacts/ContactsPickerScreen;", "Lone/me/chats/picker/AbstractPickerScreen;", "Lxo3;", "Lrg9;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "requestCode", "(I)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ContactsPickerScreen extends AbstractPickerScreen<xo3> implements rg9 {
    public static final /* synthetic */ k77[] z0;
    public final jr x0;
    public final j54 y0;

    static {
        khb khbVar = new khb(ContactsPickerScreen.class, "requestCode", "getRequestCode()I", 0);
        m7c.a.getClass();
        z0 = new k77[]{khbVar};
    }

    public ContactsPickerScreen(Bundle bundle) {
        super(bundle);
        this.x0 = new jr(Integer.class, 0, "contacts.picker.request_code.key");
        hq0 hq0Var = new hq0(this, new nl1(23, this));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 1));
        }
        tp2 tp2Var = tp2.a;
        this.y0 = new j54(tp2Var.getAccessor().d(f03.class), tp2Var.getAccessor().d(pae.class), (t97) null, 12);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Iterable l0() {
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText(h2a.I);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        layoutParams.setMargins(iX, iX, iX, iX);
        oneMeButton.setLayoutParams(layoutParams);
        a24.Z(oneMeButton, 300L, new d5(23, this));
        ez3.N(new ck5(u0().Z, new so3(oneMeButton, null), 5), getViewLifecycleScope());
        return Collections.singletonList(oneMeButton);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final lta m0() {
        return new otf(tp2.a.getAccessor().d(ok3.class), this.y0, false);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Widget n0(String str) {
        return new PickerContactsListWidget(str, null);
    }

    @Override // defpackage.rg9
    public final mnc o() {
        return mnc.CHAT_SHARE_CONTACT;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final nea o0(Context context) {
        nea neaVar = new nea(context, 6);
        neaVar.setId(f2a.Z);
        neaVar.setTitle(h2a.J);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new wda(new gw2(3, this)));
        return neaVar;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        urd.B(new uo3(3, null, 0), view);
        ez3.N(new ck5(wx3.e(((xo3) u0().c).g, getViewLifecycleOwner().R(), ob7.o), new to3(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final mua p0() {
        tp2 tp2Var = tp2.a;
        return new xo3(this.y0, tp2Var.getAccessor().d(ok3.class), tp2Var.getAccessor().d(pae.class));
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final zqd r0() {
        return hrd.a(new hge(h2a.H));
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Set v0(Bundle bundle) {
        return qw4.a;
    }

    public ContactsPickerScreen(int i) {
        this(jjd.j(new wia("contacts.picker.request_code.key", Integer.valueOf(i))));
    }
}
