package com.airtribe.meditrack.interfaces;

/**
 * Searchable
 */
public interface Searchable {

    boolean matches (String keyword);

    default boolean matchesIgnoreCase(String value, String keyword){

        return value != null && keyword != null && value.trim().toLowerCase().contains(keyword.trim().toLowerCase());

    }
}