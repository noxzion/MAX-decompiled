package defpackage;

import java.lang.ref.WeakReference;
import ru.ok.messages.contacts.profile.FrgContactAvatar;
import ru.ok.messages.views.fragments.FrgProfilePhoto;

/* loaded from: classes2.dex */
public final class y06 implements wq6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;
    public final /* synthetic */ WeakReference o;

    public /* synthetic */ y06(long j, String str, WeakReference weakReference, int i) {
        this.a = i;
        this.b = j;
        this.c = str;
        this.o = weakReference;
    }

    @Override // defpackage.wq6
    public final void f() {
        switch (this.a) {
            case 0:
                ((o2a) vl.b()).r().c(new dk4(this.c, null, this.b, 0L));
                break;
            default:
                ((o2a) vl.b()).r().c(new dk4(this.c, null, this.b, 0L));
                break;
        }
    }

    @Override // defpackage.wq6
    public final void o() {
        switch (this.a) {
            case 0:
                FrgContactAvatar frgContactAvatar = (FrgContactAvatar) this.o.get();
                if (frgContactAvatar != null && frgContactAvatar.h1() != null) {
                    frgContactAvatar.r1();
                    break;
                }
                break;
            default:
                FrgProfilePhoto frgProfilePhoto = (FrgProfilePhoto) this.o.get();
                if (frgProfilePhoto != null && frgProfilePhoto.h1() != null) {
                    frgProfilePhoto.r1();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.wq6
    public final void p(String str) {
        switch (this.a) {
            case 0:
                ((o2a) vl.b()).r().c(new bk4(this.b, 0L, "", str, null));
                break;
            default:
                ((o2a) vl.b()).r().c(new bk4(this.b, 0L, "", str, null));
                break;
        }
    }
}
