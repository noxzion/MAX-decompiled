package defpackage;

import android.content.Context;
import android.media.CamcorderProfile;
import com.facebook.soloader.NoBaseApkException;
import com.facebook.soloader.SoLoader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.ok.tracer.upload.SampleUploadWorker;

/* loaded from: classes2.dex */
public final class xhd implements j26, gu3, of3, oq1, dg9, x89 {
    public static volatile v2b a;
    public static final xhd b = new xhd();
    public static final /* synthetic */ xhd c = new xhd();
    public static final xhd o = new xhd();

    public static final lg7 d(DataInputStream dataInputStream) throws IOException {
        Object utf;
        lg7 lg7VarC = hwf.c();
        while (dataInputStream.read() == 3) {
            long j = dataInputStream.readLong();
            String utf2 = dataInputStream.readUTF();
            long j2 = dataInputStream.readLong();
            String utf3 = dataInputStream.readUTF();
            ht7 ht7Var = new ht7();
            int i = dataInputStream.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                String utf4 = dataInputStream.readUTF();
                int i3 = dataInputStream.readInt();
                if (i3 == 1) {
                    utf = dataInputStream.readUTF();
                } else if (i3 == 2) {
                    utf = Boolean.valueOf(dataInputStream.readBoolean());
                } else if (i3 == 3) {
                    utf = Long.valueOf(dataInputStream.readLong());
                } else {
                    if (i3 != 4) {
                        throw new IOException(wn6.h(i3, "Unsupported attribute value type "));
                    }
                    utf = Double.valueOf(dataInputStream.readDouble());
                }
                ht7Var.put(utf4, utf);
            }
            lg7VarC.add(new mma(j, utf2, j2, utf3, ht7Var.b()));
        }
        return hwf.a(lg7VarC);
    }

    public static final void e(DataOutputStream dataOutputStream, mma mmaVar) throws IOException {
        dataOutputStream.writeByte(3);
        dataOutputStream.writeLong(mmaVar.a);
        dataOutputStream.writeUTF(mmaVar.b);
        dataOutputStream.writeLong(mmaVar.c);
        dataOutputStream.writeUTF(mmaVar.d);
        Map map = mmaVar.e;
        dataOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            dataOutputStream.writeUTF(str);
            if (value instanceof Boolean) {
                dataOutputStream.writeInt(2);
                dataOutputStream.writeBoolean(((Boolean) value).booleanValue());
            } else if (value instanceof Long ? true : value instanceof Integer ? true : value instanceof Byte ? true : value instanceof Short) {
                dataOutputStream.writeInt(3);
                dataOutputStream.writeLong(((Number) value).longValue());
            } else if (value instanceof Double ? true : value instanceof Float) {
                dataOutputStream.writeInt(4);
                dataOutputStream.writeDouble(((Number) value).doubleValue());
            } else {
                dataOutputStream.writeInt(1);
                dataOutputStream.writeUTF(value.toString());
            }
        }
    }

    public static md4 g(xhd xhdVar, Integer num) {
        md4 md4Var;
        md4 md4Var2 = md4.REGULAR;
        xhdVar.getClass();
        byte bByteValue = num.byteValue();
        md4[] md4VarArrValues = md4.values();
        int length = md4VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                md4Var = null;
                break;
            }
            md4Var = md4VarArrValues[i];
            if (md4Var.a == bByteValue) {
                break;
            }
            i++;
        }
        return md4Var == null ? md4Var2 : md4Var;
    }

    public static boolean h(x3a x3aVar) {
        v2b v2bVar = a;
        if (v2bVar == null) {
            throw new IllegalStateException("Tracer settings are not initialized.");
        }
        if (vx3.c(v2bVar, "system.shutdown.until.ts")) {
            return true;
        }
        StringBuilder sb = new StringBuilder("system.");
        sb.append((String) x3aVar.b);
        sb.append(".shutdown.until.ts");
        return vx3.c(v2bVar, sb.toString());
    }

    public static void i() {
        tt6 tt6VarI = o2a.a.i();
        if (tt6VarI != null) {
            tt6VarI.b(1);
        }
    }

    public static j51 j(JSONObject jSONObject) {
        String strOptString;
        ge1 ge1VarB;
        String strOptString2 = jSONObject.optString("key");
        int i = 0;
        jSONObject.optInt("totalCount", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray == null) {
            return new j51(strOptString2, hw4.a);
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        if (length >= 0) {
            while (true) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("participantId")) != null && (ge1VarB = ge1.b(strOptString)) != null) {
                    arrayList.add(ge1VarB);
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return new j51(strOptString2, arrayList);
    }

    public static void l(Context context, x3a x3aVar, File file, String str, Long l, Map map, int i) {
        String str2 = (i & 16) != 0 ? null : str;
        Map map2 = (i & 128) != 0 ? iw4.a : map;
        long length = file.length();
        String name = file.getName();
        long longVersionCode = n1g.s(context.getPackageManager(), context.getPackageName()).getLongVersionCode();
        x3a x3aVar2 = new x3a(9);
        x3aVar2.M("tracer_feature_name", (String) x3aVar.b);
        x3aVar2.K("tracer_feature_uze_gzip", true);
        x3aVar2.M("tracer_sample_file_path", file.getPath());
        x3aVar2.L(length, "tracer_sample_file_size");
        x3aVar2.M("tracer_sample_file_name", name);
        x3aVar2.M("tracer_feature_tag", str2);
        x3aVar2.K("tracer_has_attr1", true);
        ((HashMap) x3aVar2.b).put("tracer_attr1", l);
        ((HashMap) x3aVar2.b).put("tracer_custom_properties_keys", (String[]) map2.keySet().toArray(new String[0]));
        x3aVar2.I(map2);
        x3aVar2.L(longVersionCode, "tracer_version_code");
        zy3 zy3VarK = x3aVar2.k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        nne nneVar = nne.a;
        Object obj = nne.c().get(xie.a);
        if ((obj instanceof cu3 ? (cu3) obj : null) == null) {
            new b2b(13).s();
        }
        itf.d(context).a((cfa) ((bfa) ((bfa) new bfa(SampleUploadWorker.class).setConstraints(new if3(3, false, true, true, false, -1L, -1L, o23.w0(linkedHashSet)))).setInputData(zy3VarK)).build());
    }

    public static long m() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }

    @Override // defpackage.oq1
    public CamcorderProfile a(int i, int i2) {
        return CamcorderProfile.get(i, i2);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        udd.s("mtf", "failure!", (Throwable) obj);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        List list = (List) obj;
        return list.isEmpty() ? hx7.a : ax7.e(list);
    }

    @Override // defpackage.oq1
    public boolean b(int i, int i2) {
        return CamcorderProfile.hasProfile(i, i2);
    }

    @Override // defpackage.dg9
    public boolean c(String str) {
        Boolean boolValueOf;
        if (SoLoader.e == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = SoLoader.c;
            reentrantReadWriteLock.readLock().lock();
            try {
                if (SoLoader.e == null) {
                    if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                        synchronized (SoLoader.class) {
                            try {
                                boolean z = !SoLoader.h.contains(str);
                                if (z) {
                                    System.loadLibrary(str);
                                }
                                boolValueOf = Boolean.valueOf(z);
                            } finally {
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                    } else if (!SoLoader.h()) {
                        throw new IllegalStateException("SoLoader.init() not yet called");
                    }
                }
                reentrantReadWriteLock.readLock().unlock();
                boolValueOf = null;
            } catch (Throwable th) {
                SoLoader.c.readLock().unlock();
                throw th;
            }
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        if (!SoLoader.k) {
            return kjd.D(str);
        }
        if (SoLoader.m != 2) {
        }
        String strMapLibraryName = System.mapLibraryName(str);
        og0 og0VarD = null;
        while (true) {
            try {
                return SoLoader.i(strMapLibraryName, str, 0, null);
            } catch (UnsatisfiedLinkError e) {
                SoLoader.c.writeLock().lock();
                if (og0VarD == null) {
                    try {
                        try {
                            og0VarD = SoLoader.d();
                        } catch (NoBaseApkException e2) {
                            throw e2;
                        } catch (Exception unused) {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        SoLoader.c.writeLock().unlock();
                        throw th2;
                    }
                }
                if (og0VarD == null || !og0VarD.i(e, SoLoader.e)) {
                    SoLoader.c.writeLock().unlock();
                    throw e;
                }
                SoLoader.f.getAndIncrement();
                SoLoader.c.writeLock().unlock();
            }
        }
        SoLoader.c.writeLock().unlock();
        throw e;
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        long J = 0;
        try {
            J = jjd.J(ws8Var, 0L);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
        }
        return Long.valueOf(J);
    }

    public x3 k(Context context, String str, smc smcVar) {
        x3 x3Var = new x3();
        int iR = smcVar.r(context, str, true);
        x3Var.b = iR;
        if (iR != 0) {
            x3Var.c = 1;
        } else {
            int iP = smcVar.p(context, str);
            x3Var.a = iP;
            if (iP != 0) {
                x3Var.c = -1;
            }
        }
        return x3Var;
    }
}
