package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.my.tracker.MyTracker;
import com.my.tracker.MyTrackerAttribution;
import com.my.tracker.MyTrackerConfig;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Provider;
import one.me.android.OneMeApplication;
import one.me.notifications.settings.screens.other.OtherNotificationsSettingsScreen;
import org.webrtc.Predicate;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class dd9 implements of3, j26, mk0, v1b, MyTrackerConfig.OkHttpClientProvider, MyTracker.AttributionListener, x89, Predicate, j75, k75, mle, Provider, otc, kt0, nbc {
    public final /* synthetic */ int a;

    public /* synthetic */ dd9(int i) {
        this.a = i;
    }

    @Override // defpackage.j75
    public d75[] a() {
        return new d75[]{new fw9()};
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                udd.r("fd9", "Can't update not started live video");
                break;
            case 1:
                udd.r("fd9", "Can't update seek");
                break;
            case 2:
                udd.r("md9", "Error in timer");
                break;
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            default:
                ConcurrentHashMap concurrentHashMap = eha.b;
                break;
            case 6:
                udd.r("xd9", "Can't hide controls");
                break;
            case 7:
                udd.r("xd9", "Can't update seek");
                break;
            case 8:
                udd.s("be9", "Can't setupUpdateAddress", (Throwable) obj);
                break;
            case 9:
                udd.s("be9", "Can't setupLiveLocationUpdate", (Throwable) obj);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                udd.s("be9", "Error in timer", (Throwable) obj);
                break;
            case 13:
                udd.r("be9", "Can't load initial live switch state");
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                udd.s("de9", "Error in extractThumbnail", (Throwable) obj);
                break;
        }
    }

    @Override // defpackage.mk0
    public Object apply(Object obj, Object obj2) {
        return new xia((Uri) obj, (Uri) obj2);
    }

    @Override // defpackage.mle
    public String c() {
        return null;
    }

    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 1);
        float f = bundle.getFloat(Integer.toString(1, 36), -1.0f);
        return f == -1.0f ? new jma() : new jma(f);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:42|(2:44|(4:46|(4:118|52|53|(2:133|147))|41|138)(4:68|(0)(3:124|71|72)|41|138))(2:85|(4:100|128|101|139))|120|87|41|138) */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0138, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0139, code lost:
    
        defpackage.udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", r0);
        r0 = defpackage.uzc.a.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0149, code lost:
    
        ((defpackage.ny9) r0.next()).getClass();
        defpackage.ny9.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0156, code lost:
    
        r0 = defpackage.hr1.t(defpackage.m4b.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x015c, code lost:
    
        if (r0 != 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x015e, code lost:
    
        if (r0 != 1) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0165, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0166, code lost:
    
        throw r0;
     */
    @Override // defpackage.x89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(defpackage.ws8 r17) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd9.f(ws8):java.lang.Object");
    }

    @Override // defpackage.nbc
    public void g(Object obj) {
        ((Bitmap) obj).recycle();
    }

    @Override // javax.inject.Provider
    public Object get() {
        return null;
    }

    @Override // com.my.tracker.MyTrackerConfig.OkHttpClientProvider
    public qw9 getOkHttpClient() {
        return ((gyb) o2a.a.getAccessor().c(gyb.class)).a;
    }

    @Override // defpackage.otc
    public int i(int i) {
        k77[] k77VarArr = OtherNotificationsSettingsScreen.Y;
        return 4;
    }

    @Override // com.my.tracker.MyTracker.AttributionListener
    public void onReceiveAttribution(MyTrackerAttribution myTrackerAttribution) {
        rf9.c.g(myTrackerAttribution.getDeeplink());
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return ((av7) obj).a.a();
            default:
                int i = ds9.a;
                return true;
        }
    }

    public /* synthetic */ dd9(OneMeApplication oneMeApplication) {
        this.a = 24;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 3:
                return ms9.j((List) obj);
            case 4:
                List list = (List) obj;
                return list.isEmpty() ? hx7.a : ax7.e(list);
            case 10:
                return (List) obj;
            default:
                ((ar8) obj).getClass();
                return 0L;
        }
    }

    @Override // defpackage.k75
    /* renamed from: a */
    public e75[] mo0a() {
        return new e75[]{new gw9()};
    }
}
