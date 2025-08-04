package defpackage;

import kotlin.NoWhenBranchMatchedException;
import one.me.profile.screens.avatars.ContactAvatarsScreen;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.arch.activity.ActivityWrapperWidget;
import ru.ok.messages.contacts.profile.ActContactAvatars;
import ru.ok.messages.views.ActProfilePhoto;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final /* synthetic */ class m6b implements i34 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Enum c;
    public final /* synthetic */ Object o;

    public /* synthetic */ m6b(long j, d8b d8bVar, c8b c8bVar) {
        this.b = j;
        this.c = d8bVar;
        this.o = c8bVar;
    }

    @Override // defpackage.i34
    public final Object a() {
        switch (this.a) {
            case 0:
                int iOrdinal = ((r6b) this.c).ordinal();
                long j = this.b;
                if (iOrdinal == 0) {
                    String strB = m7c.a(ActProfilePhoto.class).b();
                    if (strB != null) {
                        return new ActivityWrapperWidget(strB, new je2(j, 3));
                    }
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                if (iOrdinal == 1) {
                    return jue.a;
                }
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                kb5 kb5Var = (kb5) ((jb5) ((q6b) this.o).b.getValue());
                kb5Var.getClass();
                if (kb5Var.m(PmsKey.f7avatarsscreenenabled, false)) {
                    return new ContactAvatarsScreen(j);
                }
                String strB2 = m7c.a(ActContactAvatars.class).b();
                if (strB2 != null) {
                    return new ActivityWrapperWidget(strB2, new je2(j, 4));
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            default:
                return new ProfileChangeLinkScreen(this.b, (d8b) this.c, (c8b) this.o);
        }
    }

    public /* synthetic */ m6b(r6b r6bVar, q6b q6bVar, long j) {
        this.c = r6bVar;
        this.o = q6bVar;
        this.b = j;
    }
}
