/**
 * Caching Utility - similar intention with the DriverManager's final HashMap
 * Created 12.12.2026
 * jkok
 */
package io.cucumber.core.utils;

import java.util.HashMap;
import java.util.Map;

public class CacheUtils {
	private static final Map<String, Object> cache =  new HashMap<>();

	public static Object getCache(String key) {
		if (key == null) {
			ReportHelper.logFail("Cache key cannot be null");
			return null;
		}

		Object value = cache.get(key.trim());
		String valueString = "null";
		if (value != null) {
			valueString = String.valueOf(value);
		}

		ReportHelper.logPass("Getting cache key: '" + key + "' value: '" + valueString + "'");

		return value;
	}
	public static void setCache(String key, Object value) {
		if (key == null) {
			ReportHelper.logPass("Cache key cannot be null");
		}

		String valueString = "null";
		if (value != null) {
			valueString = String.valueOf(value);
		}

		if (key != null) {
			ReportHelper.logPass("Storing value: '" + valueString + "' into Cache key: '" + key.trim() + "'");
			cache.put(key.trim(), value);
		}
	}

}
