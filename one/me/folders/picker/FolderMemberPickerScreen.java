package one.me.folders.picker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import defpackage.ap3;
import defpackage.as5;
import defpackage.b0d;
import defpackage.bv2;
import defpackage.ck5;
import defpackage.cs;
import defpackage.d5a;
import defpackage.ez3;
import defpackage.f03;
import defpackage.fea;
import defpackage.grd;
import defpackage.gw2;
import defpackage.gz3;
import defpackage.h2a;
import defpackage.hge;
import defpackage.hq0;
import defpackage.hrd;
import defpackage.hw4;
import defpackage.j54;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.lta;
import defpackage.m7c;
import defpackage.mua;
import defpackage.nea;
import defpackage.ob7;
import defpackage.pae;
import defpackage.qw4;
import defpackage.s9;
import defpackage.sp2;
import defpackage.sy6;
import defpackage.v72;
import defpackage.vda;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq5;
import defpackage.wx3;
import defpackage.xq5;
import defpackage.yq5;
import defpackage.zqd;
import java.util.Set;
import kotlin.Metadata;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.chats.PickerChatsListWidget2;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lone/me/folders/picker/FolderMemberPickerScreen;", "Lone/me/chats/picker/AbstractPickerScreen;", "Lwq5;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "folderId", "resultTag", "", "membersIds", "(Ljava/lang/String;Ljava/lang/String;[J)V", "folders_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class FolderMemberPickerScreen extends AbstractPickerScreen<wq5> {
    public static final /* synthetic */ k77[] C0 = {new khb(FolderMemberPickerScreen.class, "folderId", "getFolderId()Ljava/lang/String;", 0), wn6.e(m7c.a, FolderMemberPickerScreen.class, "tag", "getTag()Ljava/lang/String;", 0)};
    public final jr A0;
    public final jr B0;
    public final sy6 x0;
    public final grd y0;
    public final j54 z0;

    public FolderMemberPickerScreen(Bundle bundle) {
        super(bundle);
        this.x0 = sy6.d;
        this.y0 = hrd.a(new hge(h2a.a0));
        as5 as5Var = as5.a;
        this.z0 = new j54(as5Var.getAccessor().d(f03.class), as5Var.getAccessor().d(pae.class), as5Var.getAccessor().d(bv2.class), v0(bundle));
        Class<String> cls = String.class;
        this.A0 = new jr(cls, "folder_id");
        this.B0 = new jr(cls, "result_tag");
        hq0 hq0Var = new hq0(this, new gz3(13, this));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 5));
        }
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getY0() {
        return this.x0;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Iterable l0() {
        return hw4.a;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final lta m0() {
        as5 as5Var = as5.a;
        return new b0d(this.z0, new sp2(as5Var.getAccessor().d(bv2.class)), as5Var.getAccessor().d(ap3.class), as5Var.getAccessor().d(f03.class), 11);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Widget n0(String str) {
        return new PickerChatsListWidget2("all.chat.folder", str, null, false, false, null, 52, null);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final nea o0(Context context) {
        nea neaVar = new nea(context, 6);
        neaVar.setId(d5a.a);
        neaVar.setTransitionName(context.getString(h2a.q));
        neaVar.setTitle(h2a.b0);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new gw2(13, this)));
        return neaVar;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(u0().Z, getViewLifecycleOwner().R(), ob7.o), new xq5(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(((wq5) u0().c).e, new yq5(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final mua p0() {
        as5 as5Var = as5.a;
        return new wq5(this.z0, as5Var.getAccessor().d(v72.class), as5Var.getAccessor().d(pae.class));
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final zqd r0() {
        return this.y0;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Set v0(Bundle bundle) {
        long[] longArray = bundle.getLongArray("preselected_ids");
        return longArray != null ? cs.h0(longArray) : qw4.a;
    }

    public FolderMemberPickerScreen(String str, String str2, long[] jArr) {
        this(jjd.j(new wia("folder_id", str), new wia("result_tag", str2), new wia("preselected_ids", jArr)));
    }
}
