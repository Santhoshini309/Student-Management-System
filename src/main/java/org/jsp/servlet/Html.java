package org.jsp.servlet;

// Makes user-entered text safe to show inside a page
final class Html {
	static String escape(Object value) {
		return String.valueOf(value).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("'", "&#39;").replace("\"", "&quot;");
	}
}
