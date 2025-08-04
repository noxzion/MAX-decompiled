package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.media3.common.VideoFrameProcessingException;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import one.me.aboutappsettings.AboutAppSettingsScreen;
import org.webrtc.NativeDoubleArrayConsumer;
import ru.ok.messages.contacts.profile.ActContactAvatars;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.AttachPhotoView;
import ru.ok.messages.views.ActProfilePhoto;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class pv0 implements otc, j75, k75, of3, tle, kt0, NativeDoubleArrayConsumer.Consumer, x89, j26, l96 {
    public final /* synthetic */ int a;
    public static final pv0 b = new pv0(0);
    public static final pv0 c = new pv0(1);
    public static final pv0 o = new pv0(2);
    public static final pv0 X = new pv0(3);
    public static final pv0 Y = new pv0(4);
    public static final pv0 Z = new pv0(5);

    public /* synthetic */ pv0(int i) {
        this.a = i;
    }

    @Override // defpackage.j75
    public d75[] a() {
        switch (this.a) {
            case 7:
                return new d75[]{new r3()};
            case 8:
            default:
                return new d75[]{new ec()};
            case 9:
                return new d75[]{new v3()};
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 11:
                HashSet hashSet = ActAttachesView.D1;
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int i = ActContactAvatars.l1;
                udd.s("ru.ok.messages.contacts.profile.ActContactAvatars", "During deleting self photo got error", (Throwable) obj);
                break;
            case 13:
                int i2 = ActContactAvatars.l1;
                udd.s("ru.ok.messages.contacts.profile.ActContactAvatars", "During making photo main got error", (Throwable) obj);
                break;
            case 21:
                ((m00) obj).i = g10.X;
                break;
            case 22:
                udd.r("uy", "Can't update not started live video");
                break;
            case 23:
                int i3 = AttachPhotoView.Y0;
                udd.s("ru.ok.messages.media.attaches.AttachPhotoView", "Can't save file", (Throwable) obj);
                break;
            case 26:
                udd.s("nt7", "loadMarkerIcon: can't load marker", (Throwable) obj);
                break;
            case 27:
                udd.s("nt7", "loadMarkerIcon: can't load marker", (Throwable) obj);
                break;
            case 28:
                udd.s("nt7", "setMapStyle: can't load map style", (Throwable) obj);
                break;
            default:
                udd.s("nt7", "loadMarkerIcon: can't load marker", (Throwable) obj);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        return Uri.fromFile((File) obj);
    }

    @Override // defpackage.l96, defpackage.h4f
    public void c(VideoFrameProcessingException videoFrameProcessingException) {
    }

    @Override // org.webrtc.NativeDoubleArrayConsumer.Consumer
    public void consume(Double[] dArr) {
    }

    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        t8[] t8VarArr;
        switch (this.a) {
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(1, 36));
                if (parcelableArrayList == null) {
                    t8VarArr = new t8[0];
                } else {
                    t8[] t8VarArr2 = new t8[parcelableArrayList.size()];
                    for (int i = 0; i < parcelableArrayList.size(); i++) {
                        t8VarArr2[i] = (t8) t8.w0.e((Bundle) parcelableArrayList.get(i));
                    }
                    t8VarArr = t8VarArr2;
                }
                return new v8(t8VarArr, bundle.getLong(Integer.toString(2, 36), 0L), bundle.getLong(Integer.toString(3, 36), -9223372036854775807L), bundle.getInt(Integer.toString(4, 36)));
            default:
                long j = bundle.getLong(Integer.toString(0, 36));
                int i2 = bundle.getInt(Integer.toString(1, 36), -1);
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(2, 36));
                int[] intArray = bundle.getIntArray(Integer.toString(3, 36));
                long[] longArray = bundle.getLongArray(Integer.toString(4, 36));
                return new t8(j, i2, intArray == null ? new int[0] : intArray, parcelableArrayList2 == null ? new Uri[0] : (Uri[]) parcelableArrayList2.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, bundle.getLong(Integer.toString(5, 36)), bundle.getBoolean(Integer.toString(6, 36)));
        }
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        return em7.a(ws8Var);
    }

    public String g(yz3 yz3Var) {
        String str = yz3Var.h;
        return str != null ? str : yz3Var.a.toString();
    }

    public ws6 h(String str) {
        ws6 ws6VarJ;
        ws6 ws6VarF = by4.f(str);
        fb4 fb4Var = new fb4(1, str);
        ws6VarF.getClass();
        Iterable t27Var = new t27(ws6VarF, fb4Var);
        if (t27Var instanceof Collection) {
            ws6VarJ = ws6.j((Collection) t27Var);
        } else {
            p1 p1Var = (p1) t27Var.iterator();
            if (p1Var.hasNext()) {
                Object next = p1Var.next();
                if (p1Var.hasNext()) {
                    ts6 ts6Var = new ts6(4);
                    ts6Var.a(next);
                    while (p1Var.hasNext()) {
                        ts6Var.a(p1Var.next());
                    }
                    ws6VarJ = ts6Var.j();
                } else {
                    ws6VarJ = ws6.n(next);
                }
            } else {
                ws6VarJ = e8c.X;
            }
        }
        return ws6VarJ.isEmpty() ? ws6VarF : ws6VarJ;
    }

    @Override // defpackage.otc
    public int i(int i) {
        int i2 = AboutAppSettingsScreen.c;
        return 4;
    }

    @Override // defpackage.tle
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i = ActProfilePhoto.c1;
        return false;
    }

    @Override // defpackage.k75
    /* renamed from: a */
    public e75[] mo0a() {
        switch (this.a) {
            case 8:
                return new e75[]{new s3()};
            case 9:
            default:
                return new e75[]{new fc(0)};
            case 10:
                return new e75[]{new w3()};
        }
    }
}
