package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Base64;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.media.trim.rangeSeekBar.RangeSeekBarView;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final /* synthetic */ class lpa implements nbc, j75, k75, of3, kt0, j26, vic, nf3, rnc, v1b {
    public final /* synthetic */ int a;

    public /* synthetic */ lpa(int i) {
        this.a = i;
    }

    @Override // defpackage.j75
    public d75[] a() {
        return new d75[]{new uib()};
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 3:
                int i = RangeSeekBarView.U0;
                udd.s("ru.ok.messages.media.trim.rangeSeekBar.RangeSeekBarView", "TimeLineView error occurred", (Throwable) obj);
                break;
            case 11:
                udd.s("i2c", "clearRecentSearch: failed", (Throwable) obj);
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                udd.s("tic", "async failed", (Throwable) obj);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                wwc wwcVar = tic.a;
                break;
            case LangUtils.HASH_SEED /* 17 */:
                Throwable th = (Throwable) obj;
                udd.s("at7", th.getMessage(), th);
                break;
            case 20:
                ((rjc) obj).b.release();
                break;
            case 21:
                ((sjc) obj).b.release();
                break;
            case 27:
                ((m00) obj).k = -1.0f;
                break;
            default:
                m00 m00Var = (m00) obj;
                m00Var.i = g10.X;
                m00Var.k = -1.0f;
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        Object utdVar;
        int i = 2;
        switch (this.a) {
            case 5:
                return Long.valueOf(((tf3) obj).n());
            case 6:
                return new o2c((i22) obj, null);
            case 7:
                return ms9.j(((i22) obj).i());
            case 8:
                return new o2c(null, (tf3) obj);
            case 9:
                return ms9.j(((i22) obj).i());
            case 10:
                o2c o2cVar = (o2c) obj;
                i22 i22Var = o2cVar.a;
                tf3 tf3Var = o2cVar.b;
                return tf3Var != null ? new prc(4, null, Collections.emptyList(), null, tf3Var, null, 0L, null) : i22Var.G() ? new prc(2, null, Collections.emptyList(), i22Var, null, null, 0L, null) : new prc(1, null, Collections.emptyList(), i22Var, null, null, 0L, null);
            case 11:
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            case LangUtils.HASH_SEED /* 17 */:
            case 20:
            case 21:
            case 22:
            default:
                return Long.valueOf(((osd) obj).a);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                c2c c2cVar = (c2c) obj;
                int iOrdinal = c2cVar.b.ordinal();
                if (iOrdinal == 1) {
                    return new vu4(c2cVar.f.a);
                }
                if (iOrdinal == 2) {
                    utdVar = new utd(c2cVar.e.a, c2cVar.d);
                } else {
                    if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            return new oi(c2cVar.d);
                        }
                        Locale locale = Locale.ENGLISH;
                        udd.r("j2c", "Unknown recentDb type " + c2cVar.c);
                        return new oi();
                    }
                    try {
                        utdVar = new c96(b.m(Protos.Attaches.Attach.Photo.parseFrom((byte[]) c2cVar.g.c)), c2cVar.d);
                    } catch (InvalidProtocolBufferNanoException e) {
                        udd.s("j2c", "Can't parse gif", e);
                        return new oi();
                    }
                }
                return utdVar;
            case 13:
                return ((OneMeRoomDatabase) obj).L();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                b2c b2cVar = (b2c) obj;
                b2cVar.getClass();
                return new y63(i, new g74(11, b2cVar));
            case 18:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        ydc ydcVarA = hb0.a();
                        ydcVarA.I(cursorRawQuery.getString(1));
                        ydcVarA.o = w3b.b(cursorRawQuery.getInt(2));
                        String string = cursorRawQuery.getString(3);
                        ydcVarA.c = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(ydcVarA.r());
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
            case 19:
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            case 23:
                return ((ii3) obj).a();
        }
    }

    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        lt0 kf6Var;
        lt0 jmaVar;
        switch (this.a) {
            case 4:
                int i = bundle.getInt(Integer.toString(0, 36), -1);
                if (i != 0) {
                    if (i == 1) {
                        swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                        float f = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                        if (f == -1.0f) {
                            kf6Var = new jma();
                        } else {
                            jmaVar = new jma(f);
                        }
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalArgumentException(m4b.h(31, i, "Unknown RatingType: "));
                            }
                            swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                            return bundle.getBoolean(Integer.toString(1, 36), false) ? new tie(bundle.getBoolean(Integer.toString(2, 36), false)) : new tie();
                        }
                        swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                        int i2 = bundle.getInt(Integer.toString(1, 36), 5);
                        float f2 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                        if (f2 != -1.0f) {
                            return new uod(i2, f2);
                        }
                        jmaVar = new uod(i2);
                    }
                    return jmaVar;
                }
                swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                if (bundle.getBoolean(Integer.toString(1, 36), false)) {
                    return new kf6(bundle.getBoolean(Integer.toString(2, 36), false));
                }
                kf6Var = new kf6();
                return kf6Var;
            default:
                swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                int i3 = bundle.getInt(Integer.toString(1, 36), 5);
                float f3 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                return f3 == -1.0f ? new uod(i3) : new uod(i3, f3);
        }
    }

    @Override // defpackage.nbc
    public void g(Object obj) {
        ((Bitmap) obj).recycle();
    }

    @Override // defpackage.rnc
    public void l() {
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return !r1g.p((String) obj);
            default:
                j10 j10Var = ((o10) obj).a;
                return j10Var == j10.c || j10Var == j10.o;
        }
    }

    @Override // defpackage.k75
    /* renamed from: a */
    public e75[] mo0a() {
        return new e75[]{new vib()};
    }
}
